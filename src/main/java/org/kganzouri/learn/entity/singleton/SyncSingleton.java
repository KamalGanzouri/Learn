package org.kganzouri.learn.entity.singleton;

/**
 * Implements the Singleton design pattern using lazy initialization with a
 * synchronized {@code getInstance()} method, returning the same instance on
 * every call.

 * The instance is created only when {@code getInstance()} is first invoked.

 * Pros: Lazy creation and thread-safe because synchronization
 *  allows only one thread to enter the method at a time.
 * Cons: Slower under high concurrency due to lock overhead on
 *  every call, even after the instance is initialized.
 */

public final class SyncSingleton {
    private static SyncSingleton INSTANCE;

    private SyncSingleton(){}

    public static synchronized SyncSingleton getInstance(){
        if(INSTANCE == null){
            INSTANCE =  new SyncSingleton();
        }
        return INSTANCE;
    }
}
