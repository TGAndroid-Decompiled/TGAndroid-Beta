package defpackage;

import android.content.Context;
public final class xb extends k3b {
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
                j3b j3bVar = this.a;
                j3bVar.q = true;
                j3bVar.J = false;
                j3bVar.K = true;
                j3bVar.H = true;
                j3bVar.c();
                return;
            case 1:
                super.a();
                j3b j3bVar2 = this.a;
                j3bVar2.q = true;
                j3bVar2.J = false;
                j3bVar2.K = true;
                j3bVar2.H = true;
                j3bVar2.c();
                return;
            case 2:
                j3b j3bVar3 = this.a;
                j3bVar3.q = true;
                j3bVar3.J = false;
                j3bVar3.H = true;
                j3bVar3.I = true;
                j3bVar3.k = am.M(-14.0f);
                j3b j3bVar4 = this.a;
                j3bVar4.x = (short) 2000;
                j3bVar4.y = (short) 3000;
                j3bVar4.r = (byte) 16;
                j3bVar4.G = false;
                j3bVar4.N = 28;
                j3bVar4.P = jwb.Bk;
                j3bVar4.c();
                return;
            case 3:
                j3b j3bVar5 = new j3b(50);
                this.a = j3bVar5;
                j3bVar5.N = 100;
                j3bVar5.L = false;
                j3bVar5.G = false;
                j3bVar5.J = true;
                j3bVar5.H = true;
                j3bVar5.I = false;
                j3bVar5.r = (byte) 4;
                j3bVar5.w = 0.98f;
                j3bVar5.v = 0.98f;
                j3bVar5.u = 0.98f;
                j3bVar5.c();
                return;
            case 4:
                j3b j3bVar6 = this.a;
                j3bVar6.q = true;
                j3bVar6.J = false;
                j3bVar6.H = true;
                j3bVar6.I = true;
                j3bVar6.k = am.M(-14.0f);
                j3b j3bVar7 = this.a;
                j3bVar7.x = (short) 2000;
                j3bVar7.y = (short) 3000;
                j3bVar7.r = (byte) 16;
                j3bVar7.G = false;
                j3bVar7.N = 28;
                j3bVar7.P = jwb.Bk;
                j3bVar7.c();
                return;
            default:
                super.a();
                j3b j3bVar8 = this.a;
                j3bVar8.q = true;
                j3bVar8.J = false;
                j3bVar8.K = true;
                j3bVar8.H = true;
                j3bVar8.c();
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
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - am.M(52.0f));
                return;
            case 3:
            default:
                super.onMeasure(i, i2);
                return;
            case 4:
                super.onMeasure(i, i2);
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - am.M(52.0f));
                return;
            case 5:
                super.onMeasure(i, i2);
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - am.M(52.0f));
                return;
        }
    }
}
