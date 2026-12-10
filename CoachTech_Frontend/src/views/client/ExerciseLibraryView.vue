<!-- <template>
  <div class="container py-4">
    <div class="d-flex justify-content-between align-items-center mb-3">
      <h4 class="fw-bold mb-0">UC-07 & UC-08: Kho bài tập</h4>
      <router-link to="/" class="btn btn-outline-secondary btn-sm">← Về Trang chủ</router-link>
    </div>

    <!-- Thanh tìm kiếm & Lọc (UC-07) -->
    <!-- <div class="card card-body mb-3"> -->
      <!-- <div class="row g-2"> -->
        <!-- <div class="col-md-4"><input type="text" class="form-control form-control-sm" placeholder="Tên bài tập..." /></div>
        <div class="col-md-3"> -->
          <!-- <select class="form-select form-select-sm">
            <option value="">-- Nhóm cơ chính --</option>
            <option>Ngực</option><option>Lưng</option><option>Chân</option><option>Vai</option><option>Tay</option><option>Bụng</option>
          </select> -->
        <!-- </div>
        <div class="col-md-3">
          <select class="form-select form-select-sm">
            <option value="">-- Dụng cụ --</option>
            <option>Thanh đòn</option><option>Tạ đơn</option><option>Máy tập</option><option>Không dụng cụ</option>
          </select>
        </div> -->
        <!-- <div class="col-md-2"><button type="button" class="btn btn-primary btn-sm w-100">Tìm kiếm</button></div>
      </div>
    </div> -->
<!-- 
    <div class="row g-3"> -->
      <!-- Danh sách kết quả rỗng -->
      <!-- <div class="col-md-7"> -->
        <!-- <div class="card"> -->
          <!-- <div class="card-header fw-bold small">Danh sách bài tập</div> -->
          <!-- <div class="card-body text-center text-muted py-5">Chưa có dữ liệu bài tập từ kho.</div> -->
        <!-- </div> -->
      <!-- </div> -->

      <!-- Khung xem chi tiết bài tập (UC-08) -->
      <!-- <div class="col-md-5"> -->
        <!-- <div class="card"> -->
          <!-- <div class="card-header fw-bold small">UC-08: Chi tiết kỹ thuật động tác</div>
          <div class="card-body small"> -->
            <!-- <div class="border bg-light text-center py-4 mb-2 text-muted">[Khung Ảnh / GIF / Mô hình 3D minh họa]</div>
            <p class="mb-1"><b>Tên bài tập:</b> ---</p>
            <p class="mb-1"><b>Nhóm cơ chính / phụ:</b> ---</p>
            <p class="mb-1"><b>Dụng cụ:</b> ---</p>
            <p class="mb-1"><b>Hướng dẫn kỹ thuật:</b> ---</p>
            <p class="mb-0 text-danger"><b>Lưu ý tránh chấn thương:</b> ---</p>
          </div> -->
        <!-- </div>
      </div>
    </div>
  </div>
</template> --> 

<script setup>
import { ref, onMounted } from "vue";
import { exerciseService } from "@/services/exerciseService";

const keyword = ref("");
const muscleGroup = ref("");
const equipment = ref("");

const exercises = ref([]);
const loading = ref(false);
const errorMessage = ref("");

const muscleGroups = ["Ngực", "Lưng", "Vai", "Tay", "Bụng", "Chân"];

const fetchExercises = async () => {
  loading.value = true;
  errorMessage.value = "";
  try {
    const response = await exerciseService.getExercises({
      keyword: keyword.value,
      muscleGroup: muscleGroup.value,
      equipment: equipment.value,
    });
    exercises.value = response.data;
  } catch (error) {
    errorMessage.value = "Không thể tải danh sách bài tập. Vui lòng thử lại.";
    console.error(error);
  } finally {
    loading.value = false;
  }
};

const resetFilters = () => {
  keyword.value = "";
  muscleGroup.value = "";
  equipment.value = "";
  fetchExercises();
};

onMounted(() => {
  fetchExercises();
});
</script>

<template>
  <div class="container py-4">
    <h2 class="mb-3">Kho bài tập (UC-07)</h2>

    <!-- Bộ lọc & tìm kiếm -->
    <div class="row g-2 mb-4">
      <div class="col-md-4">
        <input
          v-model="keyword"
          type="text"
          class="form-control"
          placeholder="Tìm theo tên bài tập..."
          @keyup.enter="fetchExercises"
        />
      </div>

      <div class="col-md-3">
        <select v-model="muscleGroup" class="form-select" @change="fetchExercises">
          <option value="">-- Tất cả nhóm cơ --</option>
          <option v-for="group in muscleGroups" :key="group" :value="group">
            {{ group }}
          </option>
        </select>
      </div>

      <div class="col-md-3">
        <input
          v-model="equipment"
          type="text"
          class="form-control"
          placeholder="Dụng cụ (VD: Dumbbell, Barbell...)"
          @keyup.enter="fetchExercises"
        />
      </div>

      <div class="col-md-2 d-flex gap-2">
        <button class="btn btn-primary w-100" @click="fetchExercises">Tìm</button>
        <button class="btn btn-outline-secondary" @click="resetFilters">Xóa</button>
      </div>
    </div>

    <!-- Trạng thái tải / lỗi / rỗng -->
    <div v-if="loading" class="alert alert-info">Đang tải dữ liệu bài tập...</div>
    <div v-else-if="errorMessage" class="alert alert-danger">{{ errorMessage }}</div>
    <div v-else-if="exercises.length === 0" class="alert alert-warning">
      Không tìm thấy bài tập phù hợp.
    </div>

    <!-- Danh sách bài tập -->
    <div v-else class="row g-3">
      <div v-for="item in exercises" :key="item.id" class="col-md-6">
        <div class="card h-100 shadow-sm">
          <div class="card-body">
            <h5 class="card-title">{{ item.name }}</h5>
            <p class="mb-1"><strong>Nhóm cơ chính:</strong> {{ item.muscleGroup }}</p>
            <p class="mb-1" v-if="item.synergistMuscles">
              <strong>Nhóm cơ phụ:</strong> {{ item.synergistMuscles }}
            </p>
            <p class="mb-2"><strong>Dụng cụ:</strong> {{ item.equipment || "Không dùng dụng cụ" }}</p>
            <p class="card-text text-muted small mb-0">{{ item.instructions }}</p>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>