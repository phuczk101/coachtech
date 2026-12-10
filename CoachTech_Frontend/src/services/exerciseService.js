import axiosClient from "./axiosClient";

export const exerciseService = {
  getExercises(params = {}) {
    return axiosClient.get("/exercises", { params });
  },
};