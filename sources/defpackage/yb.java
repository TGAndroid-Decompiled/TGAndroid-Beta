package defpackage;

import android.content.Context;
public final class yb extends o3b {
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
                n3b n3bVar = this.a;
                n3bVar.q = true;
                n3bVar.J = false;
                n3bVar.K = true;
                n3bVar.H = true;
                n3bVar.c();
                return;
            case 1:
                super.a();
                n3b n3bVar2 = this.a;
                n3bVar2.q = true;
                n3bVar2.J = false;
                n3bVar2.K = true;
                n3bVar2.H = true;
                n3bVar2.c();
                return;
            case 2:
                n3b n3bVar3 = this.a;
                n3bVar3.q = true;
                n3bVar3.J = false;
                n3bVar3.H = true;
                n3bVar3.I = true;
                n3bVar3.k = bm.M(-14.0f);
                n3b n3bVar4 = this.a;
                n3bVar4.x = (short) 2000;
                n3bVar4.y = (short) 3000;
                n3bVar4.r = (byte) 16;
                n3bVar4.G = false;
                n3bVar4.N = 28;
                n3bVar4.P = nwb.Bk;
                n3bVar4.c();
                return;
            case 3:
                n3b n3bVar5 = new n3b(50);
                this.a = n3bVar5;
                n3bVar5.N = 100;
                n3bVar5.L = false;
                n3bVar5.G = false;
                n3bVar5.J = true;
                n3bVar5.H = true;
                n3bVar5.I = false;
                n3bVar5.r = (byte) 4;
                n3bVar5.w = 0.98f;
                n3bVar5.v = 0.98f;
                n3bVar5.u = 0.98f;
                n3bVar5.c();
                return;
            case 4:
                n3b n3bVar6 = this.a;
                n3bVar6.q = true;
                n3bVar6.J = false;
                n3bVar6.H = true;
                n3bVar6.I = true;
                n3bVar6.k = bm.M(-14.0f);
                n3b n3bVar7 = this.a;
                n3bVar7.x = (short) 2000;
                n3bVar7.y = (short) 3000;
                n3bVar7.r = (byte) 16;
                n3bVar7.G = false;
                n3bVar7.N = 28;
                n3bVar7.P = nwb.Bk;
                n3bVar7.c();
                return;
            default:
                super.a();
                n3b n3bVar8 = this.a;
                n3bVar8.q = true;
                n3bVar8.J = false;
                n3bVar8.K = true;
                n3bVar8.H = true;
                n3bVar8.c();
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
