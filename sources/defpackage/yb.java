package defpackage;

import android.content.Context;
public final class yb extends gya {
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
                fya fyaVar = this.a;
                fyaVar.q = true;
                fyaVar.J = false;
                fyaVar.K = true;
                fyaVar.H = true;
                fyaVar.c();
                return;
            case 1:
                super.a();
                fya fyaVar2 = this.a;
                fyaVar2.q = true;
                fyaVar2.J = false;
                fyaVar2.K = true;
                fyaVar2.H = true;
                fyaVar2.c();
                return;
            case 2:
                fya fyaVar3 = this.a;
                fyaVar3.q = true;
                fyaVar3.J = false;
                fyaVar3.H = true;
                fyaVar3.I = true;
                fyaVar3.k = pm.M(-14.0f);
                fya fyaVar4 = this.a;
                fyaVar4.x = (short) 2000;
                fyaVar4.y = (short) 3000;
                fyaVar4.r = (byte) 16;
                fyaVar4.G = false;
                fyaVar4.N = 28;
                fyaVar4.P = ave.vk;
                fyaVar4.c();
                return;
            case 3:
                fya fyaVar5 = new fya(50);
                this.a = fyaVar5;
                fyaVar5.N = 100;
                fyaVar5.L = false;
                fyaVar5.G = false;
                fyaVar5.J = true;
                fyaVar5.H = true;
                fyaVar5.I = false;
                fyaVar5.r = (byte) 4;
                fyaVar5.w = 0.98f;
                fyaVar5.v = 0.98f;
                fyaVar5.u = 0.98f;
                fyaVar5.c();
                return;
            case 4:
                fya fyaVar6 = this.a;
                fyaVar6.q = true;
                fyaVar6.J = false;
                fyaVar6.H = true;
                fyaVar6.I = true;
                fyaVar6.k = pm.M(-14.0f);
                fya fyaVar7 = this.a;
                fyaVar7.x = (short) 2000;
                fyaVar7.y = (short) 3000;
                fyaVar7.r = (byte) 16;
                fyaVar7.G = false;
                fyaVar7.N = 28;
                fyaVar7.P = ave.vk;
                fyaVar7.c();
                return;
            default:
                super.a();
                fya fyaVar8 = this.a;
                fyaVar8.q = true;
                fyaVar8.J = false;
                fyaVar8.K = true;
                fyaVar8.H = true;
                fyaVar8.c();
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
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - pm.M(52.0f));
                return;
            case 3:
            default:
                super.onMeasure(i, i2);
                return;
            case 4:
                super.onMeasure(i, i2);
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - pm.M(52.0f));
                return;
            case 5:
                super.onMeasure(i, i2);
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - pm.M(52.0f));
                return;
        }
    }
}
