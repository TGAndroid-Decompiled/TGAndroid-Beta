package defpackage;

import android.graphics.Rect;
import android.text.Layout;
import android.text.StaticLayout;
public final class vu9 implements u4c {
    public final byte a = 0;
    public final Object b;
    public final Object c;

    public vu9(StaticLayout staticLayout, Rect rect) {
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
                vmd vmdVar = (vmd) obj;
                wmd wmdVar = vmdVar.h;
                if (wmdVar == null) {
                    wmd wmdVar2 = new wmd(vmdVar);
                    vmdVar.h = wmdVar2;
                    return wmdVar2;
                }
                return wmdVar;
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
                return ((j2a) this.c).a0;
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
                j2a j2aVar = (j2a) this.c;
                return (j2aVar.Y - j2aVar.p0) + ((vmd) this.b).b;
        }
    }

    @Override
    public final int getY() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                return ((j2a) this.c).Z + ((vmd) this.b).c;
        }
    }

    public vu9(j2a j2aVar, vmd vmdVar) {
        this.c = j2aVar;
        this.b = vmdVar;
    }
}
