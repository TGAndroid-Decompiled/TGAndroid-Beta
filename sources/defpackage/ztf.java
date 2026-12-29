package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
public final class ztf {
    public int[] A;
    public int[] B;
    public boolean C;
    public boolean D;
    public int E;
    Path F;
    public Bitmap G;
    public byte H;
    public long I;
    public long J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public float U;
    public float V;
    public float W;
    public float X;
    public float Y;
    public float Z;
    public final String a;
    public float a0;
    public TL_wallet.nftItem b;
    public float b0;
    public final tm c;
    public float c0;
    public final ImageReceiver d;
    public final auf d0;
    public final ytf e;
    public final ytf f;
    public final ytf g;
    public final ytf h;
    public final ytf i;
    public final ytf j;
    public final ytf k;
    public final ytf l;
    public final ytf m;
    public final ytf n;
    public final ytf o;
    public final ytf p;
    public final ytf q;
    public final ytf r;
    public final ytf[] s;
    public final jsc t;
    public Bitmap u;
    public Bitmap v;
    public Bitmap w;
    public Canvas x;
    public int[] y;
    public int[] z;

    public ztf(auf aufVar, TL_wallet.nftItem nftitem) {
        e eVar = aufVar.a;
        this.d0 = aufVar;
        this.c = new tm(this, aufVar, (byte) 6);
        this.d = new ImageReceiver(aufVar.Q);
        ytf ytfVar = new ytf(0.0f, 900.0f, 0.86f);
        this.e = ytfVar;
        ytf ytfVar2 = new ytf(0.0f, 900.0f, 0.86f);
        this.f = ytfVar2;
        ytf ytfVar3 = new ytf(1.0f, 420.0f, 0.78f);
        this.g = ytfVar3;
        ytf ytfVar4 = new ytf(1.0f, 700.0f, 0.9f);
        this.h = ytfVar4;
        ytf ytfVar5 = new ytf(0.0f, 700.0f, 0.9f);
        this.i = ytfVar5;
        ytf ytfVar6 = new ytf(0.0f, 380.0f, 0.82f);
        this.j = ytfVar6;
        ytf ytfVar7 = new ytf(0.0f, 30.0f, 1.0f);
        this.k = ytfVar7;
        ytf ytfVar8 = new ytf(0.0f, 520.0f, 0.62f);
        this.l = ytfVar8;
        ytf ytfVar9 = new ytf(0.0f, 300.0f, 1.0f);
        this.m = ytfVar9;
        ytf ytfVar10 = new ytf(0.0f, 150.0f, 0.82f);
        this.n = ytfVar10;
        ytf ytfVar11 = new ytf(0.0f, 150.0f, 0.82f);
        this.o = ytfVar11;
        ytf ytfVar12 = new ytf(0.0f, 240.0f, 1.0f);
        this.p = ytfVar12;
        ytf ytfVar13 = new ytf(0.0f, 700.0f, 1.0f);
        this.q = ytfVar13;
        ytf ytfVar14 = new ytf(1.0f, 260.0f, 1.0f);
        this.r = ytfVar14;
        this.s = new ytf[]{ytfVar, ytfVar2, ytfVar3, ytfVar4, ytfVar5, ytfVar6, ytfVar7, ytfVar8, ytfVar9, ytfVar10, ytfVar11, ytfVar12, ytfVar13, ytfVar14};
        this.E = -2;
        this.V = 1.0f;
        this.c0 = 1.0f;
        this.b = nftitem;
        this.a = nftitem.address;
        ArrayList<xrc> arrayList = nftitem.gift.attributes;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            xrc xrcVar = arrayList.get(i);
            i++;
            xrc xrcVar2 = xrcVar;
            if (xrcVar2 instanceof jsc) {
                this.t = (jsc) xrcVar2;
            }
            if (xrcVar2 instanceof psc) {
                this.d.b0(au5.b(((psc) xrcVar2).document), "60_60_firstframe", null, null, nftitem.gift, 1);
            }
        }
        nhf nhfVar = new nhf(this, (byte) 5);
        tm tmVar = this.c;
        tmVar.k1 = nhfVar;
        this.d.k1 = nhfVar;
        tmVar.d = eVar.getCurrentAccount();
        this.d.d = eVar.getCurrentAccount();
        tm tmVar2 = this.c;
        tmVar2.y0 = false;
        tmVar2.L(1);
        this.c.b0(au5.b(nftitem.gift.getDocument()), "120_120_nolimit", null, null, nftitem.gift, 1);
        if (aufVar.isAttachedToWindow()) {
            this.c.H();
            this.d.H();
        }
    }

    public final Bitmap a() {
        int i;
        auf aufVar = this.d0;
        RectF rectF = aufVar.I;
        tm tmVar = this.c;
        Bitmap m = tmVar.m();
        if (m != null && !m.isRecycled()) {
            ic9 x = tmVar.x();
            if (x == null) {
                i = 0;
            } else {
                i = x.e0;
            }
            Bitmap bitmap = this.v;
            if (bitmap != null && this.G == m && this.E == i) {
                return this.u;
            }
            this.G = m;
            this.E = i;
            if (bitmap == null) {
                this.v = Bitmap.createBitmap(288, 288, Bitmap.Config.ARGB_8888);
                this.x = new Canvas(this.v);
            }
            this.v.eraseColor(0);
            rectF.set(10.0f, 10.0f, 278.0f, 278.0f);
            this.x.drawBitmap(m, (Rect) null, rectF, aufVar.H);
            if (this.C) {
                this.D = true;
            } else {
                c();
            }
            return this.u;
        }
        return this.u;
    }

    public final boolean b() {
        byte b = this.H;
        if (b == 2 || b == 1) {
            return true;
        }
        return false;
    }

    public final void c() {
        int[] iArr;
        boolean z;
        int[] iArr2 = this.y;
        if (iArr2 == null) {
            int[] iArr3 = new int[82944];
            this.y = iArr3;
            this.z = new int[82944];
            this.A = new int[82944];
            ks3 ks3Var = bwf.a;
            this.B = new int[288];
            iArr = iArr3;
        } else {
            iArr = iArr2;
        }
        this.v.getPixels(iArr, 0, 288, 0, 0, 288, 288);
        this.C = true;
        this.D = false;
        if (this.w == null) {
            z = true;
        } else {
            z = false;
        }
        int[] iArr4 = this.y;
        int[] iArr5 = this.z;
        int[] iArr6 = this.A;
        ?? r8 = this.B;
        ks3 ks3Var2 = bwf.a;
        if (ks3Var2 == null) {
            ks3Var2 = new ks3("walletStickerOutline", true);
            bwf.a = ks3Var2;
        }
        ks3Var2.postRunnable(new jga(this, iArr4, iArr5, iArr6, (Serializable) r8, z, (byte) 15));
    }
}
