package ss.calculator.implementation;

import java.util.Stack;
import ss.calculator.Calculator;
import ss.calculator.DivideByZeroException;
import ss.calculator.StackEmptyException;

public class ConcreteCalculator implements Calculator {
    private Stack<Double> values;

    public ConcreteCalculator() {
        values = new Stack<>();
    }

    @Override
    public void push(double value) {
        values.push(value);
    }

    @Override
    public double pop() throws StackEmptyException {
        if (values.empty()) {
            throw new StackEmptyException("Stack empty");
        }
        return values.pop();
    }

    @Override
    public void add() throws StackEmptyException {
        if (values.size() < 2) {
            throw new StackEmptyException("Stack empty");
        }
        values.push(values.pop() + values.pop());
    }

    @Override
    public void sub() throws StackEmptyException {
        if (values.size() < 2) {
            throw new StackEmptyException("Stack empty");
        }
        values.push(-values.pop() + values.pop());
    }

    @Override
    public void mult() throws StackEmptyException {
        if (values.size() < 2) {
            throw new StackEmptyException("Stack empty");
        }
        values.push(values.pop() * values.pop());
    }

    @Override
    public void div() throws DivideByZeroException, StackEmptyException {
        if (values.size() < 2) {
            throw new StackEmptyException("Stack empty");
        }
        double denominator = values.pop();
        double numerator = values.pop();
        if (denominator == 0) {
            values.push(Double.NaN);
            throw new DivideByZeroException("Division by zero");
        }
        values.push(numerator / denominator);
    }

    @Override
    public void dup() throws StackEmptyException {
        if (values.empty()) {
            throw new StackEmptyException("Stack empty");
        }
        values.push(values.peek());
    }

    @Override
    public void mod() throws DivideByZeroException, StackEmptyException {
        if (values.size() < 2) {
            throw new StackEmptyException("Stack empty");
        }
        double denominator = values.pop();
        double numerator = values.pop();
        if (denominator == 0) {
            values.push(Double.NaN);
            throw new DivideByZeroException("Division by zero");
        }
        values.push(numerator % denominator);
    }
}