package defpackage;

import android.graphics.Rect;
import android.text.Layout;
import android.text.StaticLayout;
public final class yn9 implements twb {
    public final byte a = 0;
    public final Object b;
    public final Object c;

    public yn9(StaticLayout staticLayout, Rect rect) {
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
                lcd lcdVar = (lcd) obj;
                mcd mcdVar = lcdVar.h;
                if (mcdVar == null) {
                    mcd mcdVar2 = new mcd(lcdVar);
                    lcdVar.h = mcdVar2;
                    return mcdVar2;
                }
                return mcdVar;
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
                return ((mv9) this.c).X;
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
                mv9 mv9Var = (mv9) this.c;
                return (mv9Var.V - mv9Var.m0) + ((lcd) this.b).b;
        }
    }

    @Override
    public final int getY() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                return ((mv9) this.c).W + ((lcd) this.b).c;
        }
    }

    public yn9(mv9 mv9Var, lcd lcdVar) {
        this.c = mv9Var;
        this.b = lcdVar;
    }
}
