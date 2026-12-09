package defpackage;

import android.widget.FrameLayout;
import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
public final class wka implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public wka(keb kebVar, ArrayList arrayList, TL_stories.TL_stories_stories tL_stories_stories, int i) {
        this.a = (byte) 8;
        this.c = kebVar;
        this.e = arrayList;
        this.d = tL_stories_stories;
        this.b = i;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wka.run():void");
    }

    public wka(gf9 gf9Var, int i, ArrayList arrayList, Serializable serializable, byte b) {
        this.a = b;
        this.c = gf9Var;
        this.b = i;
        this.e = arrayList;
        this.d = serializable;
    }

    public wka(int i, Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }

    public wka(FrameLayout frameLayout, int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = frameLayout;
        this.b = i;
        this.d = obj;
        this.e = obj2;
    }

    public wka(FrameLayout frameLayout, Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = frameLayout;
        this.d = obj;
        this.e = obj2;
        this.b = i;
    }

    public wka(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }
}
