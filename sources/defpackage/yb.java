package defpackage;

import android.content.Context;
public final class yb extends a5b {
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
                z4b z4bVar = this.a;
                z4bVar.q = true;
                z4bVar.J = false;
                z4bVar.K = true;
                z4bVar.H = true;
                z4bVar.c();
                return;
            case 1:
                super.a();
                z4b z4bVar2 = this.a;
                z4bVar2.q = true;
                z4bVar2.J = false;
                z4bVar2.K = true;
                z4bVar2.H = true;
                z4bVar2.c();
                return;
            case 2:
                z4b z4bVar3 = this.a;
                z4bVar3.q = true;
                z4bVar3.J = false;
                z4bVar3.H = true;
                z4bVar3.I = true;
                z4bVar3.k = bm.M(-14.0f);
                z4b z4bVar4 = this.a;
                z4bVar4.x = (short) 2000;
                z4bVar4.y = (short) 3000;
                z4bVar4.r = (byte) 16;
                z4bVar4.G = false;
                z4bVar4.N = 28;
                z4bVar4.P = eyb.vk;
                z4bVar4.c();
                return;
            case 3:
                z4b z4bVar5 = new z4b(50);
                this.a = z4bVar5;
                z4bVar5.N = 100;
                z4bVar5.L = false;
                z4bVar5.G = false;
                z4bVar5.J = true;
                z4bVar5.H = true;
                z4bVar5.I = false;
                z4bVar5.r = (byte) 4;
                z4bVar5.w = 0.98f;
                z4bVar5.v = 0.98f;
                z4bVar5.u = 0.98f;
                z4bVar5.c();
                return;
            case 4:
                z4b z4bVar6 = this.a;
                z4bVar6.q = true;
                z4bVar6.J = false;
                z4bVar6.H = true;
                z4bVar6.I = true;
                z4bVar6.k = bm.M(-14.0f);
                z4b z4bVar7 = this.a;
                z4bVar7.x = (short) 2000;
                z4bVar7.y = (short) 3000;
                z4bVar7.r = (byte) 16;
                z4bVar7.G = false;
                z4bVar7.N = 28;
                z4bVar7.P = eyb.vk;
                z4bVar7.c();
                return;
            default:
                super.a();
                z4b z4bVar8 = this.a;
                z4bVar8.q = true;
                z4bVar8.J = false;
                z4bVar8.K = true;
                z4bVar8.H = true;
                z4bVar8.c();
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
