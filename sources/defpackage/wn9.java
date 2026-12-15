package defpackage;

import android.graphics.Rect;
import android.text.Layout;
import android.text.StaticLayout;
public final class wn9 implements rwb {
    public final byte a = 0;
    public final Object b;
    public final Object c;

    public wn9(StaticLayout staticLayout, Rect rect) {
        this.b = staticLayout;
        this.c = rect;
    }

    @Override
    public final Layout a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return (StaticLayout) obj;
            default:
                jcd jcdVar = (jcd) obj;
                kcd kcdVar = jcdVar.h;
                if (kcdVar == null) {
                    kcd kcdVar2 = new kcd(jcdVar);
                    jcdVar.h = kcdVar2;
                    return kcdVar2;
                }
                return kcdVar;
        }
    }

    @Override
    public final Rect c() {
        switch (this.a) {
            case 0:
                return (Rect) this.c;
            default:
                return null;
        }
    }

    @Override
    public final CharSequence getPrefix() {
        byte b = this.a;
        return null;
    }

    @Override
    public final int getRow() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                return ((kv9) this.c).X;
        }
    }

    @Override
    public final CharSequence getText() {
        switch (this.a) {
            case 0:
                StaticLayout staticLayout = (StaticLayout) this.b;
                if (staticLayout == null) {
                    return null;
                }
                return staticLayout.getText();
            default:
                Layout a = a();
                if (a == null) {
                    return null;
                }
                return a.getText();
        }
    }

    @Override
    public final int getX() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                kv9 kv9Var = (kv9) this.c;
                return (kv9Var.V - kv9Var.m0) + ((jcd) this.b).b;
        }
    }

    @Override
    public final int getY() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                return ((kv9) this.c).W + ((jcd) this.b).c;
        }
    }

    public wn9(kv9 kv9Var, jcd jcdVar) {
        this.c = kv9Var;
        this.b = jcdVar;
    }
}
