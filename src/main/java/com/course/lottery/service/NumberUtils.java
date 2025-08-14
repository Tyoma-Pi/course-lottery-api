package com.course.lottery.service;

import com.course.lottery.api.error.BadRequestException;

import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public final class NumberUtils {
    private NumberUtils() {}

    public static final int MIN = 1;
    public static final int MAX = 36;
    public static final int PICK = 5;

    public static Set<Integer> validateAndNormalize(Collection<Integer> numbers) {
        if (numbers == null) throw new BadRequestException("Числа не должны быть null-значениями.");
        if (numbers.size() != PICK) throw new BadRequestException("Должно быть строго 5 чисел.");
        for (Integer number : numbers) {
            if (number == null) throw new BadRequestException("Числа не должны содержать null-значения.");
            if (number < MIN || number > MAX) throw new BadRequestException("Числа должны находиться в диапазоне от 1 до 36");
        }
        Set<Integer> uniqueNumbers = new LinkedHashSet<>(numbers);
        if (uniqueNumbers.size() != PICK) throw new BadRequestException("Числа должны быть уникальными.");
        return uniqueNumbers.stream().sorted().collect(Collectors.toCollection(LinkedHashSet::new));
    }

    public static Set<Integer> randomWinning() {
        List<Integer> winnerPool = IntStream.rangeClosed(MIN, MAX).boxed().collect(Collectors.toList());
        Collections.shuffle(winnerPool, ThreadLocalRandom.current());
        return winnerPool.subList(0, PICK).stream()
        .sorted()
        .collect(Collectors.toCollection(LinkedHashSet::new));
    }

    public static List<Integer> toList(Set<Integer> numbers) {
        return numbers == null ? List.of() : numbers.stream().sorted().toList();
    }
}
