package defpackage;

import android.content.Context;
public final class yb extends teb {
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
                seb sebVar = this.a;
                sebVar.q = true;
                sebVar.J = false;
                sebVar.K = true;
                sebVar.H = true;
                sebVar.c();
                return;
            case 1:
                super.a();
                seb sebVar2 = this.a;
                sebVar2.q = true;
                sebVar2.J = false;
                sebVar2.K = true;
                sebVar2.H = true;
                sebVar2.c();
                return;
            case 2:
                seb sebVar3 = this.a;
                sebVar3.q = true;
                sebVar3.J = false;
                sebVar3.H = true;
                sebVar3.I = true;
                sebVar3.k = cn.M(-14.0f);
                seb sebVar4 = this.a;
                sebVar4.x = (short) 2000;
                sebVar4.y = (short) 3000;
                sebVar4.r = (byte) 16;
                sebVar4.G = false;
                sebVar4.N = 28;
                sebVar4.P = l8c.vk;
                sebVar4.c();
                return;
            case 3:
                seb sebVar5 = new seb(50);
                this.a = sebVar5;
                sebVar5.N = 100;
                sebVar5.L = false;
                sebVar5.G = false;
                sebVar5.J = true;
                sebVar5.H = true;
                sebVar5.I = false;
                sebVar5.r = (byte) 4;
                sebVar5.w = 0.98f;
                sebVar5.v = 0.98f;
                sebVar5.u = 0.98f;
                sebVar5.c();
                return;
            case 4:
                seb sebVar6 = this.a;
                sebVar6.q = true;
                sebVar6.J = false;
                sebVar6.H = true;
                sebVar6.I = true;
                sebVar6.k = cn.M(-14.0f);
                seb sebVar7 = this.a;
                sebVar7.x = (short) 2000;
                sebVar7.y = (short) 3000;
                sebVar7.r = (byte) 16;
                sebVar7.G = false;
                sebVar7.N = 28;
                sebVar7.P = l8c.vk;
                sebVar7.c();
                return;
            default:
                super.a();
                seb sebVar8 = this.a;
                sebVar8.q = true;
                sebVar8.J = false;
                sebVar8.K = true;
                sebVar8.H = true;
                sebVar8.c();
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
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - cn.M(52.0f));
                return;
            case 3:
            default:
                super.onMeasure(i, i2);
                return;
            case 4:
                super.onMeasure(i, i2);
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - cn.M(52.0f));
                return;
            case 5:
                super.onMeasure(i, i2);
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - cn.M(52.0f));
                return;
        }
    }
}
