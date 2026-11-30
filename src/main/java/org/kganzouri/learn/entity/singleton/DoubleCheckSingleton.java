package org.kganzouri.learn.entity.singleton;

/**
 * Implements the Singleton design pattern using lazy initialization with
 * double-checked locking, returning the same instance on every call.

 * The instance is created on first access, while subsequent calls read
 * from a local variable and avoid synchronization overhead once initialized.

 * Pros: Lazy creation, thread-safe under concurrency, and fast
 * lock-free reads after initialization.
 * Cons: More verbose and error-prone than simpler patterns; requires
 * {@code volatile} to prevent instruction reordering during construction.
 */

public final class DoubleCheckSingleton {
    private static volatile DoubleCheckSingleton INSTANCE;

    private DoubleCheckSingleton(){}

    public static DoubleCheckSingleton getInstance(){
        DoubleCheckSingleton local = INSTANCE;
        if(local == null){
            synchronized (DoubleCheckSingleton.class){
                local = INSTANCE;
                if (local == null){
                    INSTANCE = local = new DoubleCheckSingleton();
                }
            }
        }
        return local;
    }
}
