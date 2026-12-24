package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public abstract class yyf {
    public static boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, h4g h4gVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(h4gVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(h4gVar) != obj && atomicReferenceFieldUpdater.get(h4gVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
