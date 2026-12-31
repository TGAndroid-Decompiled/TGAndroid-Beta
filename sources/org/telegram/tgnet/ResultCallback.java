package org.telegram.tgnet;
public interface ResultCallback<T> {
    void onComplete(T t);

    void onError(Throwable th);

    void onError(jxb jxbVar);
}
