package defpackage;

import android.graphics.Rect;
import android.text.Layout;
import android.text.StaticLayout;
public final class wm9 implements zub {
    public final byte a = 0;
    public final Object b;
    public final Object c;

    public wm9(StaticLayout staticLayout, Rect rect) {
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
                mad madVar = (mad) obj;
                nad nadVar = madVar.h;
                if (nadVar == null) {
                    nad nadVar2 = new nad(madVar);
                    madVar.h = nadVar2;
                    return nadVar2;
                }
                return nadVar;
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
                return ((iu9) this.c).X;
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
                iu9 iu9Var = (iu9) this.c;
                return (iu9Var.V - iu9Var.m0) + ((mad) this.b).b;
        }
    }

    @Override
    public final int getY() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                return ((iu9) this.c).W + ((mad) this.b).c;
        }
    }

    public wm9(iu9 iu9Var, mad madVar) {
        this.c = iu9Var;
        this.b = madVar;
    }
}
