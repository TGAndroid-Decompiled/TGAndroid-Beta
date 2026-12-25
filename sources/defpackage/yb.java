package defpackage;

import android.content.Context;
public final class yb extends udb {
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
                tdb tdbVar = this.a;
                tdbVar.q = true;
                tdbVar.J = false;
                tdbVar.K = true;
                tdbVar.H = true;
                tdbVar.c();
                return;
            case 1:
                super.a();
                tdb tdbVar2 = this.a;
                tdbVar2.q = true;
                tdbVar2.J = false;
                tdbVar2.K = true;
                tdbVar2.H = true;
                tdbVar2.c();
                return;
            case 2:
                tdb tdbVar3 = this.a;
                tdbVar3.q = true;
                tdbVar3.J = false;
                tdbVar3.H = true;
                tdbVar3.I = true;
                tdbVar3.k = cn.M(-14.0f);
                tdb tdbVar4 = this.a;
                tdbVar4.x = (short) 2000;
                tdbVar4.y = (short) 3000;
                tdbVar4.r = (byte) 16;
                tdbVar4.G = false;
                tdbVar4.N = 28;
                tdbVar4.P = d7c.vk;
                tdbVar4.c();
                return;
            case 3:
                tdb tdbVar5 = new tdb(50);
                this.a = tdbVar5;
                tdbVar5.N = 100;
                tdbVar5.L = false;
                tdbVar5.G = false;
                tdbVar5.J = true;
                tdbVar5.H = true;
                tdbVar5.I = false;
                tdbVar5.r = (byte) 4;
                tdbVar5.w = 0.98f;
                tdbVar5.v = 0.98f;
                tdbVar5.u = 0.98f;
                tdbVar5.c();
                return;
            case 4:
                tdb tdbVar6 = this.a;
                tdbVar6.q = true;
                tdbVar6.J = false;
                tdbVar6.H = true;
                tdbVar6.I = true;
                tdbVar6.k = cn.M(-14.0f);
                tdb tdbVar7 = this.a;
                tdbVar7.x = (short) 2000;
                tdbVar7.y = (short) 3000;
                tdbVar7.r = (byte) 16;
                tdbVar7.G = false;
                tdbVar7.N = 28;
                tdbVar7.P = d7c.vk;
                tdbVar7.c();
                return;
            default:
                super.a();
                tdb tdbVar8 = this.a;
                tdbVar8.q = true;
                tdbVar8.J = false;
                tdbVar8.K = true;
                tdbVar8.H = true;
                tdbVar8.c();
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
