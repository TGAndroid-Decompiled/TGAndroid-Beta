package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class wd8 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public wd8(de8 de8Var, g83 g83Var, TL_stories.StoryItem storyItem) {
        this.a = (byte) 1;
        this.c = de8Var;
        this.d = g83Var;
        this.b = storyItem;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wd8.run():void");
    }

    public wd8(qe8 qe8Var, TLRPC.TL_error tL_error, TLObject tLObject, boolean z) {
        this.a = (byte) 2;
        this.c = qe8Var;
        this.b = tL_error;
        this.d = tLObject;
    }

    public wd8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }
}
