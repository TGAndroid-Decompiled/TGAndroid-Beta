package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class vu6 implements Runnable {
    public final byte a = 2;
    public final boolean b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public vu6(as6 as6Var, boolean z, TLRPC.PhotoSize photoSize, z77 z77Var, TLRPC.Photo photo, boolean z2, TLRPC.Document document) {
        this.d = as6Var;
        this.b = z;
        this.e = photoSize;
        this.f = z77Var;
        this.h = photo;
        this.c = z2;
        this.n = document;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vu6.run():void");
    }

    public vu6(cw6 cw6Var, Integer num, ArrayList arrayList, boolean z, boolean z2, ArrayList[] arrayListArr, Runnable runnable) {
        this.d = cw6Var;
        this.e = num;
        this.f = arrayList;
        this.b = z;
        this.c = z2;
        this.h = arrayListArr;
        this.n = runnable;
    }

    public vu6(i47 i47Var, boolean z, k47 k47Var, String str, jxb jxbVar, TLObject tLObject, boolean z2) {
        this.d = i47Var;
        this.b = z;
        this.e = k47Var;
        this.f = str;
        this.h = jxbVar;
        this.n = tLObject;
        this.c = z2;
    }

    public vu6(gg7 gg7Var, sf7 sf7Var, jxb jxbVar, e eVar, TLMethod tLMethod, boolean z, boolean z2) {
        this.d = gg7Var;
        this.e = sf7Var;
        this.f = jxbVar;
        this.h = eVar;
        this.n = tLMethod;
        this.b = z;
        this.c = z2;
    }

    public vu6(zxa zxaVar, TLObject tLObject, boolean z, TLRPC.Document document, boolean z2, jxb jxbVar, tie tieVar) {
        this.d = zxaVar;
        this.e = tLObject;
        this.b = z;
        this.f = document;
        this.c = z2;
        this.h = jxbVar;
        this.n = tieVar;
    }
}
