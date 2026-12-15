package defpackage;

import android.content.Context;
public final class yb extends c5b {
    public final byte r;

    public yb(Context context, byte b) {
        super(context);
        this.r = b;
    }

    @Override
    public final void a() {
        switch (this.r) {
            case 0:
                super.a();
                b5b b5bVar = this.a;
                b5bVar.q = true;
                b5bVar.J = false;
                b5bVar.K = true;
                b5bVar.H = true;
                b5bVar.c();
                return;
            case 1:
                super.a();
                b5b b5bVar2 = this.a;
                b5bVar2.q = true;
                b5bVar2.J = false;
                b5bVar2.K = true;
                b5bVar2.H = true;
                b5bVar2.c();
                return;
            case 2:
                b5b b5bVar3 = this.a;
                b5bVar3.q = true;
                b5bVar3.J = false;
                b5bVar3.H = true;
                b5bVar3.I = true;
                b5bVar3.k = bm.M(-14.0f);
                b5b b5bVar4 = this.a;
                b5bVar4.x = (short) 2000;
                b5bVar4.y = (short) 3000;
                b5bVar4.r = (byte) 16;
                b5bVar4.G = false;
                b5bVar4.N = 28;
                b5bVar4.P = gyb.vk;
                b5bVar4.c();
                return;
            case 3:
                b5b b5bVar5 = new b5b(50);
                this.a = b5bVar5;
                b5bVar5.N = 100;
                b5bVar5.L = false;
                b5bVar5.G = false;
                b5bVar5.J = true;
                b5bVar5.H = true;
                b5bVar5.I = false;
                b5bVar5.r = (byte) 4;
                b5bVar5.w = 0.98f;
                b5bVar5.v = 0.98f;
                b5bVar5.u = 0.98f;
                b5bVar5.c();
                return;
            case 4:
                b5b b5bVar6 = this.a;
                b5bVar6.q = true;
                b5bVar6.J = false;
                b5bVar6.H = true;
                b5bVar6.I = true;
                b5bVar6.k = bm.M(-14.0f);
                b5b b5bVar7 = this.a;
                b5bVar7.x = (short) 2000;
                b5bVar7.y = (short) 3000;
                b5bVar7.r = (byte) 16;
                b5bVar7.G = false;
                b5bVar7.N = 28;
                b5bVar7.P = gyb.vk;
                b5bVar7.c();
                return;
            default:
                super.a();
                b5b b5bVar8 = this.a;
                b5bVar8.q = true;
                b5bVar8.J = false;
                b5bVar8.K = true;
                b5bVar8.H = true;
                b5bVar8.c();
                return;
        }
    }

    @Override
    public final int getStarsRectWidth() {
        switch (this.r) {
            case 0:
                return getMeasuredWidth();
            case 1:
                return getMeasuredWidth();
            case 2:
            default:
                return super.getStarsRectWidth();
            case 3:
                return getMeasuredWidth();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.r) {
            case 2:
                super.onMeasure(i, i2);
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - bm.M(52.0f));
                return;
            case 3:
            default:
                super.onMeasure(i, i2);
                return;
            case 4:
                super.onMeasure(i, i2);
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - bm.M(52.0f));
                return;
            case 5:
                super.onMeasure(i, i2);
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - bm.M(52.0f));
                return;
        }
    }
}
