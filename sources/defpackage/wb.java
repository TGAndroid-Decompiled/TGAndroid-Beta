package defpackage;

import android.content.Context;
public final class wb extends j3b {
    public final byte r;

    public wb(Context context, byte b) {
        super(context);
        this.r = b;
    }

    @Override
    public final void a() {
        switch (this.r) {
            case 0:
                super.a();
                i3b i3bVar = this.a;
                i3bVar.q = true;
                i3bVar.J = false;
                i3bVar.K = true;
                i3bVar.H = true;
                i3bVar.c();
                return;
            case 1:
                super.a();
                i3b i3bVar2 = this.a;
                i3bVar2.q = true;
                i3bVar2.J = false;
                i3bVar2.K = true;
                i3bVar2.H = true;
                i3bVar2.c();
                return;
            case 2:
                i3b i3bVar3 = this.a;
                i3bVar3.q = true;
                i3bVar3.J = false;
                i3bVar3.H = true;
                i3bVar3.I = true;
                i3bVar3.k = nm.M(-14.0f);
                i3b i3bVar4 = this.a;
                i3bVar4.x = (short) 2000;
                i3bVar4.y = (short) 3000;
                i3bVar4.r = (byte) 16;
                i3bVar4.G = false;
                i3bVar4.N = 28;
                i3bVar4.P = aje.vk;
                i3bVar4.c();
                return;
            case 3:
                i3b i3bVar5 = new i3b(50);
                this.a = i3bVar5;
                i3bVar5.N = 100;
                i3bVar5.L = false;
                i3bVar5.G = false;
                i3bVar5.J = true;
                i3bVar5.H = true;
                i3bVar5.I = false;
                i3bVar5.r = (byte) 4;
                i3bVar5.w = 0.98f;
                i3bVar5.v = 0.98f;
                i3bVar5.u = 0.98f;
                i3bVar5.c();
                return;
            case 4:
                i3b i3bVar6 = this.a;
                i3bVar6.q = true;
                i3bVar6.J = false;
                i3bVar6.H = true;
                i3bVar6.I = true;
                i3bVar6.k = nm.M(-14.0f);
                i3b i3bVar7 = this.a;
                i3bVar7.x = (short) 2000;
                i3bVar7.y = (short) 3000;
                i3bVar7.r = (byte) 16;
                i3bVar7.G = false;
                i3bVar7.N = 28;
                i3bVar7.P = aje.vk;
                i3bVar7.c();
                return;
            default:
                super.a();
                i3b i3bVar8 = this.a;
                i3bVar8.q = true;
                i3bVar8.J = false;
                i3bVar8.K = true;
                i3bVar8.H = true;
                i3bVar8.c();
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
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - nm.M(52.0f));
                return;
            case 3:
            default:
                super.onMeasure(i, i2);
                return;
            case 4:
                super.onMeasure(i, i2);
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - nm.M(52.0f));
                return;
            case 5:
                super.onMeasure(i, i2);
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - nm.M(52.0f));
                return;
        }
    }
}
