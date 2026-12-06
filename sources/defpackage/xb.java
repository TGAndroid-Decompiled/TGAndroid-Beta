package defpackage;

import android.content.Context;
public final class xb extends t2b {
    public final byte r;

    public xb(Context context, byte b) {
        super(context);
        this.r = b;
    }

    @Override
    public final void a() {
        switch (this.r) {
            case 0:
                super.a();
                s2b s2bVar = this.a;
                s2bVar.q = true;
                s2bVar.J = false;
                s2bVar.K = true;
                s2bVar.H = true;
                s2bVar.c();
                return;
            case 1:
                super.a();
                s2b s2bVar2 = this.a;
                s2bVar2.q = true;
                s2bVar2.J = false;
                s2bVar2.K = true;
                s2bVar2.H = true;
                s2bVar2.c();
                return;
            case 2:
                s2b s2bVar3 = this.a;
                s2bVar3.q = true;
                s2bVar3.J = false;
                s2bVar3.H = true;
                s2bVar3.I = true;
                s2bVar3.k = ul.M(-14.0f);
                s2b s2bVar4 = this.a;
                s2bVar4.x = (short) 2000;
                s2bVar4.y = (short) 3000;
                s2bVar4.r = (byte) 16;
                s2bVar4.G = false;
                s2bVar4.N = 28;
                s2bVar4.P = svb.Bk;
                s2bVar4.c();
                return;
            case 3:
                s2b s2bVar5 = new s2b(50);
                this.a = s2bVar5;
                s2bVar5.N = 100;
                s2bVar5.L = false;
                s2bVar5.G = false;
                s2bVar5.J = true;
                s2bVar5.H = true;
                s2bVar5.I = false;
                s2bVar5.r = (byte) 4;
                s2bVar5.w = 0.98f;
                s2bVar5.v = 0.98f;
                s2bVar5.u = 0.98f;
                s2bVar5.c();
                return;
            case 4:
                s2b s2bVar6 = this.a;
                s2bVar6.q = true;
                s2bVar6.J = false;
                s2bVar6.H = true;
                s2bVar6.I = true;
                s2bVar6.k = ul.M(-14.0f);
                s2b s2bVar7 = this.a;
                s2bVar7.x = (short) 2000;
                s2bVar7.y = (short) 3000;
                s2bVar7.r = (byte) 16;
                s2bVar7.G = false;
                s2bVar7.N = 28;
                s2bVar7.P = svb.Bk;
                s2bVar7.c();
                return;
            default:
                super.a();
                s2b s2bVar8 = this.a;
                s2bVar8.q = true;
                s2bVar8.J = false;
                s2bVar8.K = true;
                s2bVar8.H = true;
                s2bVar8.c();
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
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - ul.M(52.0f));
                return;
            case 3:
            default:
                super.onMeasure(i, i2);
                return;
            case 4:
                super.onMeasure(i, i2);
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - ul.M(52.0f));
                return;
            case 5:
                super.onMeasure(i, i2);
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - ul.M(52.0f));
                return;
        }
    }
}
