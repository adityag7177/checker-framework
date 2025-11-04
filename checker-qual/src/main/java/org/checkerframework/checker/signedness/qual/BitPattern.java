package org.checkerframework.checker.signedness.qual;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.checkerframework.framework.qual.SubtypeOf;

/**
 * The value is a bit pattern that should not be interpreted numerically. Bit patterns are
 * manipulated using bitwise operations rather than arithmetic operations.
 *
 * <p>Examples include the return value of {@code Double.doubleToLongBits} and values used as
 * bitsets.
 *
 * <p>This type qualifier allows all bitwise operators ({@code &}, {@code |}, {@code ^}, {@code ~})
 * and shift operators ({@code <<}, {@code >>}, {@code >>>}). It forbids all arithmetic operators
 * ({@code +}, {@code -}, {@code *}, {@code /}, {@code %}), unary increment/decrement ({@code ++},
 * {@code --}), and string concatenation.
 *
 * @checker_framework.manual #signedness-checker Signedness Checker
 */
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE_USE, ElementType.TYPE_PARAMETER})
@SubtypeOf({UnknownSignedness.class})
public @interface BitPattern {}
