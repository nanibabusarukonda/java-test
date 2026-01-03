package com.college.service;

public class StudentService {

    public double calculateDiscountedFee(double fee, double discountPercent, String department) {
            return fee - (fee * discountPercent / 100);
    }
}