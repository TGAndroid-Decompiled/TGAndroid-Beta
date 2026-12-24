package defpackage;

import android.content.Context;
public final class yb extends v6b {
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
                u6b u6bVar = this.a;
                u6bVar.q = true;
                u6bVar.J = false;
                u6bVar.K = true;
                u6bVar.H = true;
                u6bVar.c();
                return;
            case 1:
                super.a();
                u6b u6bVar2 = this.a;
                u6bVar2.q = true;
                u6bVar2.J = false;
                u6bVar2.K = true;
                u6bVar2.H = true;
                u6bVar2.c();
                return;
            case 2:
                u6b u6bVar3 = this.a;
                u6bVar3.q = true;
                u6bVar3.J = false;
                u6bVar3.H = true;
                u6bVar3.I = true;
                u6bVar3.k = bm.M(-14.0f);
                u6b u6bVar4 = this.a;
                u6bVar4.x = (short) 2000;
                u6bVar4.y = (short) 3000;
                u6bVar4.r = (byte) 16;
                u6bVar4.G = false;
                u6bVar4.N = 28;
                u6bVar4.P = p0c.vk;
                u6bVar4.c();
                return;
            case 3:
                u6b u6bVar5 = new u6b(50);
                this.a = u6bVar5;
                u6bVar5.N = 100;
                u6bVar5.L = false;
                u6bVar5.G = false;
                u6bVar5.J = true;
                u6bVar5.H = true;
                u6bVar5.I = false;
                u6bVar5.r = (byte) 4;
                u6bVar5.w = 0.98f;
                u6bVar5.v = 0.98f;
                u6bVar5.u = 0.98f;
                u6bVar5.c();
                return;
            case 4:
                u6b u6bVar6 = this.a;
                u6bVar6.q = true;
                u6bVar6.J = false;
                u6bVar6.H = true;
                u6bVar6.I = true;
                u6bVar6.k = bm.M(-14.0f);
                u6b u6bVar7 = this.a;
                u6bVar7.x = (short) 2000;
                u6bVar7.y = (short) 3000;
                u6bVar7.r = (byte) 16;
                u6bVar7.G = false;
                u6bVar7.N = 28;
                u6bVar7.P = p0c.vk;
                u6bVar7.c();
                return;
            default:
                super.a();
                u6b u6bVar8 = this.a;
                u6bVar8.q = true;
                u6bVar8.J = false;
                u6bVar8.K = true;
                u6bVar8.H = true;
                u6bVar8.c();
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
