package defpackage;

import android.content.Context;
public final class yb extends neb {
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
                meb mebVar = this.a;
                mebVar.q = true;
                mebVar.J = false;
                mebVar.K = true;
                mebVar.H = true;
                mebVar.c();
                return;
            case 1:
                super.a();
                meb mebVar2 = this.a;
                mebVar2.q = true;
                mebVar2.J = false;
                mebVar2.K = true;
                mebVar2.H = true;
                mebVar2.c();
                return;
            case 2:
                meb mebVar3 = this.a;
                mebVar3.q = true;
                mebVar3.J = false;
                mebVar3.H = true;
                mebVar3.I = true;
                mebVar3.k = an.M(-14.0f);
                meb mebVar4 = this.a;
                mebVar4.x = (short) 2000;
                mebVar4.y = (short) 3000;
                mebVar4.r = (byte) 16;
                mebVar4.G = false;
                mebVar4.N = 28;
                mebVar4.P = ord.vk;
                mebVar4.c();
                return;
            case 3:
                meb mebVar5 = new meb(50);
                this.a = mebVar5;
                mebVar5.N = 100;
                mebVar5.L = false;
                mebVar5.G = false;
                mebVar5.J = true;
                mebVar5.H = true;
                mebVar5.I = false;
                mebVar5.r = (byte) 4;
                mebVar5.w = 0.98f;
                mebVar5.v = 0.98f;
                mebVar5.u = 0.98f;
                mebVar5.c();
                return;
            case 4:
                meb mebVar6 = this.a;
                mebVar6.q = true;
                mebVar6.J = false;
                mebVar6.H = true;
                mebVar6.I = true;
                mebVar6.k = an.M(-14.0f);
                meb mebVar7 = this.a;
                mebVar7.x = (short) 2000;
                mebVar7.y = (short) 3000;
                mebVar7.r = (byte) 16;
                mebVar7.G = false;
                mebVar7.N = 28;
                mebVar7.P = ord.vk;
                mebVar7.c();
                return;
            default:
                super.a();
                meb mebVar8 = this.a;
                mebVar8.q = true;
                mebVar8.J = false;
                mebVar8.K = true;
                mebVar8.H = true;
                mebVar8.c();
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
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - an.M(52.0f));
                return;
            case 3:
            default:
                super.onMeasure(i, i2);
                return;
            case 4:
                super.onMeasure(i, i2);
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - an.M(52.0f));
                return;
            case 5:
                super.onMeasure(i, i2);
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - an.M(52.0f));
                return;
        }
    }
}
