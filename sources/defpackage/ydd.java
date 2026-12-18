package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
public final class ydd {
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
    public final im c;
    public float c0;
    public final ImageReceiver d;
    public final zdd d0;
    public final xdd e;
    public final xdd f;
    public final xdd g;
    public final xdd h;
    public final xdd i;
    public final xdd j;
    public final xdd k;
    public final xdd l;
    public final xdd m;
    public final xdd n;
    public final xdd o;
    public final xdd p;
    public final xdd q;
    public final xdd r;
    public final xdd[] s;
    public final TL_stars.starGiftAttributeBackdrop t;
    public Bitmap u;
    public Bitmap v;
    public Bitmap w;
    public Canvas x;
    public int[] y;
    public int[] z;

    public ydd(zdd zddVar, TL_wallet.nftItem nftitem) {
        e eVar = zddVar.a;
        this.d0 = zddVar;
        this.c = new im(this, zddVar, (byte) 7);
        this.d = new ImageReceiver(zddVar.Q);
        xdd xddVar = new xdd(0.0f, 900.0f, 0.86f);
        this.e = xddVar;
        xdd xddVar2 = new xdd(0.0f, 900.0f, 0.86f);
        this.f = xddVar2;
        xdd xddVar3 = new xdd(1.0f, 420.0f, 0.78f);
        this.g = xddVar3;
        xdd xddVar4 = new xdd(1.0f, 700.0f, 0.9f);
        this.h = xddVar4;
        xdd xddVar5 = new xdd(0.0f, 700.0f, 0.9f);
        this.i = xddVar5;
        xdd xddVar6 = new xdd(0.0f, 380.0f, 0.82f);
        this.j = xddVar6;
        xdd xddVar7 = new xdd(0.0f, 30.0f, 1.0f);
        this.k = xddVar7;
        xdd xddVar8 = new xdd(0.0f, 520.0f, 0.62f);
        this.l = xddVar8;
        xdd xddVar9 = new xdd(0.0f, 300.0f, 1.0f);
        this.m = xddVar9;
        xdd xddVar10 = new xdd(0.0f, 150.0f, 0.82f);
        this.n = xddVar10;
        xdd xddVar11 = new xdd(0.0f, 150.0f, 0.82f);
        this.o = xddVar11;
        xdd xddVar12 = new xdd(0.0f, 240.0f, 1.0f);
        this.p = xddVar12;
        xdd xddVar13 = new xdd(0.0f, 700.0f, 1.0f);
        this.q = xddVar13;
        xdd xddVar14 = new xdd(1.0f, 260.0f, 1.0f);
        this.r = xddVar14;
        this.s = new xdd[]{xddVar, xddVar2, xddVar3, xddVar4, xddVar5, xddVar6, xddVar7, xddVar8, xddVar9, xddVar10, xddVar11, xddVar12, xddVar13, xddVar14};
        this.E = -2;
        this.V = 1.0f;
        this.c0 = 1.0f;
        this.b = nftitem;
        this.a = nftitem.address;
        ArrayList<TL_stars.StarGiftAttribute> arrayList = nftitem.gift.attributes;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            TL_stars.StarGiftAttribute starGiftAttribute = arrayList.get(i);
            i++;
            TL_stars.StarGiftAttribute starGiftAttribute2 = starGiftAttribute;
            if (starGiftAttribute2 instanceof TL_stars.starGiftAttributeBackdrop) {
                this.t = (TL_stars.starGiftAttributeBackdrop) starGiftAttribute2;
            }
            if (starGiftAttribute2 instanceof TL_stars.starGiftAttributePattern) {
                this.d.c0(qy5.b(((TL_stars.starGiftAttributePattern) starGiftAttribute2).document), "60_60_firstframe", null, null, nftitem.gift, 1);
            }
        }
        t6c t6cVar = new t6c(this, (byte) 24);
        im imVar = this.c;
        imVar.k1 = t6cVar;
        this.d.k1 = t6cVar;
        imVar.d = eVar.getCurrentAccount();
        this.d.d = eVar.getCurrentAccount();
        im imVar2 = this.c;
        imVar2.y0 = false;
        imVar2.L(1);
        this.c.c0(qy5.b(nftitem.gift.getDocument()), "120_120_nolimit", null, null, nftitem.gift, 1);
        if (zddVar.isAttachedToWindow()) {
            this.c.H();
            this.d.H();
        }
    }

    public final Bitmap a() {
        int i;
        zdd zddVar = this.d0;
        RectF rectF = zddVar.I;
        im imVar = this.c;
        Bitmap m = imVar.m();
        if (m != null && !m.isRecycled()) {
            bi9 x = imVar.x();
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
            this.x.drawBitmap(m, (Rect) null, rectF, zddVar.H);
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
            ju3 ju3Var = zfd.a;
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
        ju3 ju3Var2 = zfd.a;
        if (ju3Var2 == null) {
            ju3Var2 = new ju3("walletStickerOutline", true);
            zfd.a = ju3Var2;
        }
        ju3Var2.postRunnable(new una(this, iArr4, iArr5, iArr6, (Serializable) r8, z, (byte) 15));
    }
}
