package org.example;

        public abstract class Plant {

            private String name;
            private double length;

            public Plant(String name, double length) {
                this.name = name;
                this.length = length;
            }

            public String getName() {
                return name;
            }

            public double getLength() {
                return length;
            }

            public abstract double CalculateLiquid();

        }
