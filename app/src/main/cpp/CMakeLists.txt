cmake_minimum_required(VERSION 3.22.1)

project(mktbridge)

add_library(mktbridge SHARED mktbridge.cpp)

find_library(log-lib log)

target_link_libraries(mktbridge ${log-lib} dl)
