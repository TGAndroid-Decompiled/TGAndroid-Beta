package defpackage;

import android.content.Context;
public final class yb extends z4b {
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
                y4b y4bVar = this.a;
                y4bVar.q = true;
                y4bVar.J = false;
                y4bVar.K = true;
                y4bVar.H = true;
                y4bVar.c();
                return;
            case 1:
                super.a();
                y4b y4bVar2 = this.a;
                y4bVar2.q = true;
                y4bVar2.J = false;
                y4bVar2.K = true;
                y4bVar2.H = true;
                y4bVar2.c();
                return;
            case 2:
                y4b y4bVar3 = this.a;
                y4bVar3.q = true;
                y4bVar3.J = false;
                y4bVar3.H = true;
                y4bVar3.I = true;
                y4bVar3.k = bm.M(-14.0f);
                y4b y4bVar4 = this.a;
                y4bVar4.x = (short) 2000;
                y4bVar4.y = (short) 3000;
                y4bVar4.r = (byte) 16;
                y4bVar4.G = false;
                y4bVar4.N = 28;
                y4bVar4.P = cyb.vk;
                y4bVar4.c();
                return;
            case 3:
                y4b y4bVar5 = new y4b(50);
                this.a = y4bVar5;
                y4bVar5.N = 100;
                y4bVar5.L = false;
                y4bVar5.G = false;
                y4bVar5.J = true;
                y4bVar5.H = true;
                y4bVar5.I = false;
                y4bVar5.r = (byte) 4;
                y4bVar5.w = 0.98f;
                y4bVar5.v = 0.98f;
                y4bVar5.u = 0.98f;
                y4bVar5.c();
                return;
            case 4:
                y4b y4bVar6 = this.a;
                y4bVar6.q = true;
                y4bVar6.J = false;
                y4bVar6.H = true;
                y4bVar6.I = true;
                y4bVar6.k = bm.M(-14.0f);
                y4b y4bVar7 = this.a;
                y4bVar7.x = (short) 2000;
                y4bVar7.y = (short) 3000;
                y4bVar7.r = (byte) 16;
                y4bVar7.G = false;
                y4bVar7.N = 28;
                y4bVar7.P = cyb.vk;
                y4bVar7.c();
                return;
            default:
                super.a();
                y4b y4bVar8 = this.a;
                y4bVar8.q = true;
                y4bVar8.J = false;
                y4bVar8.K = true;
                y4bVar8.H = true;
                y4bVar8.c();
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
