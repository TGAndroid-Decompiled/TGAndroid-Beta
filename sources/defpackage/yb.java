package defpackage;

import android.content.Context;
public final class yb extends w4b {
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
                v4b v4bVar = this.a;
                v4bVar.q = true;
                v4bVar.J = false;
                v4bVar.K = true;
                v4bVar.H = true;
                v4bVar.c();
                return;
            case 1:
                super.a();
                v4b v4bVar2 = this.a;
                v4bVar2.q = true;
                v4bVar2.J = false;
                v4bVar2.K = true;
                v4bVar2.H = true;
                v4bVar2.c();
                return;
            case 2:
                v4b v4bVar3 = this.a;
                v4bVar3.q = true;
                v4bVar3.J = false;
                v4bVar3.H = true;
                v4bVar3.I = true;
                v4bVar3.k = bm.M(-14.0f);
                v4b v4bVar4 = this.a;
                v4bVar4.x = (short) 2000;
                v4bVar4.y = (short) 3000;
                v4bVar4.r = (byte) 16;
                v4bVar4.G = false;
                v4bVar4.N = 28;
                v4bVar4.P = vxb.vk;
                v4bVar4.c();
                return;
            case 3:
                v4b v4bVar5 = new v4b(50);
                this.a = v4bVar5;
                v4bVar5.N = 100;
                v4bVar5.L = false;
                v4bVar5.G = false;
                v4bVar5.J = true;
                v4bVar5.H = true;
                v4bVar5.I = false;
                v4bVar5.r = (byte) 4;
                v4bVar5.w = 0.98f;
                v4bVar5.v = 0.98f;
                v4bVar5.u = 0.98f;
                v4bVar5.c();
                return;
            case 4:
                v4b v4bVar6 = this.a;
                v4bVar6.q = true;
                v4bVar6.J = false;
                v4bVar6.H = true;
                v4bVar6.I = true;
                v4bVar6.k = bm.M(-14.0f);
                v4b v4bVar7 = this.a;
                v4bVar7.x = (short) 2000;
                v4bVar7.y = (short) 3000;
                v4bVar7.r = (byte) 16;
                v4bVar7.G = false;
                v4bVar7.N = 28;
                v4bVar7.P = vxb.vk;
                v4bVar7.c();
                return;
            default:
                super.a();
                v4b v4bVar8 = this.a;
                v4bVar8.q = true;
                v4bVar8.J = false;
                v4bVar8.K = true;
                v4bVar8.H = true;
                v4bVar8.c();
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
