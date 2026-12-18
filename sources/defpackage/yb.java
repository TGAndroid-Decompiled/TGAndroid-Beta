package defpackage;

import android.content.Context;
public final class yb extends wcb {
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
                vcb vcbVar = this.a;
                vcbVar.q = true;
                vcbVar.J = false;
                vcbVar.K = true;
                vcbVar.H = true;
                vcbVar.c();
                return;
            case 1:
                super.a();
                vcb vcbVar2 = this.a;
                vcbVar2.q = true;
                vcbVar2.J = false;
                vcbVar2.K = true;
                vcbVar2.H = true;
                vcbVar2.c();
                return;
            case 2:
                vcb vcbVar3 = this.a;
                vcbVar3.q = true;
                vcbVar3.J = false;
                vcbVar3.H = true;
                vcbVar3.I = true;
                vcbVar3.k = cm.M(-14.0f);
                vcb vcbVar4 = this.a;
                vcbVar4.x = (short) 2000;
                vcbVar4.y = (short) 3000;
                vcbVar4.r = (byte) 16;
                vcbVar4.G = false;
                vcbVar4.N = 28;
                vcbVar4.P = j6c.vk;
                vcbVar4.c();
                return;
            case 3:
                vcb vcbVar5 = new vcb(50);
                this.a = vcbVar5;
                vcbVar5.N = 100;
                vcbVar5.L = false;
                vcbVar5.G = false;
                vcbVar5.J = true;
                vcbVar5.H = true;
                vcbVar5.I = false;
                vcbVar5.r = (byte) 4;
                vcbVar5.w = 0.98f;
                vcbVar5.v = 0.98f;
                vcbVar5.u = 0.98f;
                vcbVar5.c();
                return;
            case 4:
                vcb vcbVar6 = this.a;
                vcbVar6.q = true;
                vcbVar6.J = false;
                vcbVar6.H = true;
                vcbVar6.I = true;
                vcbVar6.k = cm.M(-14.0f);
                vcb vcbVar7 = this.a;
                vcbVar7.x = (short) 2000;
                vcbVar7.y = (short) 3000;
                vcbVar7.r = (byte) 16;
                vcbVar7.G = false;
                vcbVar7.N = 28;
                vcbVar7.P = j6c.vk;
                vcbVar7.c();
                return;
            default:
                super.a();
                vcb vcbVar8 = this.a;
                vcbVar8.q = true;
                vcbVar8.J = false;
                vcbVar8.K = true;
                vcbVar8.H = true;
                vcbVar8.c();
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
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - cm.M(52.0f));
                return;
            case 3:
            default:
                super.onMeasure(i, i2);
                return;
            case 4:
                super.onMeasure(i, i2);
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - cm.M(52.0f));
                return;
            case 5:
                super.onMeasure(i, i2);
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - cm.M(52.0f));
                return;
        }
    }
}
