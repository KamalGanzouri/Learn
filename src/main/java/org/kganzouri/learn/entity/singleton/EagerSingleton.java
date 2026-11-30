package org.kganzouri.learn.entity.singleton;

/**
 * Implements the Singleton design pattern using eager initialization,
 * returning the same instance every time {@code getInstance()} is called.

 * The instance is created when the class is loaded into memory at the startup of the app.

 *  Pros: Thread-safe by default with no race conditions or locking overhead.
 *  Cons: Adds startup and memory overhead if the instance is heavy or never used.
 */

public final class EagerSingleton {
    private static final EagerSingleton INSTANCE = new EagerSingleton();

    private EagerSingleton(){}

    public static EagerSingleton getInstance(){
        return INSTANCE;
    }
}
