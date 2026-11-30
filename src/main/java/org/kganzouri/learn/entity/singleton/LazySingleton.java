package org.kganzouri.learn.entity.singleton;

/**
 * Implements the Singleton design pattern using lazy initialization,
 * returning the same instance every time {@code getInstance()} is called.

 * The instance is created when getInstance() is called.

 *  Pros: Avoids creation cost until the instance is actually needed.
 *  Cons: Not thread-safe; two threads can both see {@code null}
 *      at the same time and create two separate instances.
 */

public final class LazySingleton {
    private static LazySingleton INSTANCE;

    private LazySingleton(){}

    public static LazySingleton getInstance(){
        if(INSTANCE == null){
            INSTANCE =  new LazySingleton();
        }
        return INSTANCE;
    }
}
