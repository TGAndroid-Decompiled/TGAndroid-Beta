package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.RelativeSizeSpan;
import android.util.StateSet;
import android.view.MotionEvent;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
public final class z75 {
    public static final HashMap Y;
    public StaticLayout A;
    public TextPaint B;
    public TextPaint C;
    public TextPaint D;
    public TextPaint E;
    public TextPaint F;
    public Paint G;
    public TextPaint H;
    public Paint I;
    public Paint J;
    public Paint K;
    public Paint L;
    public RectF M;
    public RectF N;
    public Rect O;
    public Rect P;
    public int[] Q;
    public int R;
    public w2a S;
    public ug7 T;
    public boolean U;
    public ImageReceiver[] a;
    public ld0[] b;
    public final bf2 c;
    public ImageReceiver d;
    public CharSequence[] e;
    public TLRPC.Chat[] f;
    public float[] g;
    public boolean[] h;
    public Rect[] i;
    public boolean[] j;
    public int m;
    public float n;
    public String o;
    public int p;
    public int q;
    public int r;
    public int s;
    public Drawable t;
    public String u;
    public int v;
    public StaticLayout w;
    public StaticLayout x;
    public StaticLayout y;
    public StaticLayout z;
    public int k = 0;
    public int l = 0;
    public int V = -1;
    public boolean W = false;
    public boolean X = false;

    static {
        HashMap hashMap = new HashMap();
        Y = hashMap;
        y40.s(1, hashMap, "1⃣", 3, "2⃣");
        y40.s(6, hashMap, "3⃣", 12, "4⃣");
        hashMap.put(24, "5⃣");
    }

    public z75(bf2 bf2Var) {
        this.c = bf2Var;
    }

    public final boolean a(MotionEvent motionEvent) {
        ug7 ug7Var = this.T;
        if (ug7Var != null && ug7Var.z3()) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            if (motionEvent.getAction() == 0) {
                int i = 0;
                while (true) {
                    Rect[] rectArr = this.i;
                    if (i < rectArr.length) {
                        if (rectArr[i].contains(x, y)) {
                            this.V = i;
                            this.S.setHotspot(x, y);
                            this.W = true;
                            c(true);
                            return true;
                        }
                        i++;
                    } else if (this.P.contains(x, y)) {
                        this.X = true;
                        return true;
                    }
                }
            } else if (motionEvent.getAction() == 1) {
                if (this.W) {
                    bf2 bf2Var = this.c;
                    if (bf2Var.getDelegate() != null) {
                        bf2Var.getDelegate().f0(bf2Var, this.V);
                    }
                    bf2Var.playSoundEffect(0);
                    c(false);
                    this.W = false;
                }
                if (this.X) {
                    this.X = false;
                    ug7 ug7Var2 = this.T;
                    if (ug7Var2 != null && ug7Var2.k != null) {
                        np0.e(ug7Var2, new di2(ug7Var2, (byte) 5), new ao0((byte) 1));
                        return false;
                    }
                }
            } else if (motionEvent.getAction() != 2 && motionEvent.getAction() == 3) {
                if (this.W) {
                    c(false);
                }
                this.W = false;
                this.X = false;
            }
        }
        return false;
    }

    public final void b(Canvas canvas, int i, int i2, f6c f6cVar) {
        float f;
        TextPaint textPaint;
        float f2;
        float f3;
        float f4;
        uo7 d;
        int u0;
        int i3;
        Canvas canvas2 = canvas;
        ug7 ug7Var = this.T;
        if (ug7Var != null && ug7Var.z3()) {
            w2a w2aVar = this.S;
            bf2 bf2Var = this.c;
            int i4 = 0;
            if (w2aVar == null) {
                int v0 = j6c.v0(null, j6c.c6, false);
                this.R = v0;
                w2a V = j6c.V(v0, 12, 12);
                this.S = V;
                V.setCallback(bf2Var);
            }
            this.E.setColor(j6c.i2.getColor());
            this.F.setColor(j6c.p1(0.45f, j6c.i2.getColor()));
            this.G.setColor(j6c.p1(0.15f, j6c.i2.getColor()));
            this.H.setColor(j6c.i2.getColor());
            boolean T3 = this.T.T3();
            TextPaint textPaint2 = this.D;
            if (T3) {
                int i5 = j6c.Ib;
                textPaint2.setColor(j6c.u0(i5, f6cVar));
                this.I.setColor(j6c.u0(i5, f6cVar));
                this.J.setColor(j6c.u0(j6c.Lb, f6cVar));
            } else {
                int i6 = j6c.vd;
                textPaint2.setColor(j6c.u0(i6, f6cVar));
                this.I.setColor(j6c.u0(i6, f6cVar));
                this.J.setColor(j6c.u0(j6c.Fd, f6cVar));
            }
            if (this.U) {
                this.I.setColor(j6c.u0(j6c.Ok, f6cVar));
            }
            canvas2.save();
            int M = i2 - cm.M(4.0f);
            canvas2.translate(M, i);
            this.P.set(M, i, this.l + M, this.k + i);
            canvas2.saveLayer(0.0f, 0.0f, this.l, this.k, this.K, 31);
            this.d.g(canvas2);
            float f5 = this.l / 2.0f;
            float M2 = cm.M(106.0f);
            int M3 = cm.M(12.0f) + this.O.width();
            int M4 = cm.M(10.0f) + this.O.height();
            this.M.set(f5 - ((cm.M(2.0f) + M3) / 2.0f), M2 - ((cm.M(2.0f) + M4) / 2.0f), ((cm.M(2.0f) + M3) / 2.0f) + f5, ((cm.M(2.0f) + M4) / 2.0f) + M2);
            canvas2.drawRoundRect(this.M, cm.M(11.0f), cm.M(11.0f), this.L);
            float f6 = M3 / 2.0f;
            float f7 = M4 / 2.0f;
            this.M.set(f5 - f6, M2 - f7, f5 + f6, M2 + f7);
            canvas2.drawRoundRect(this.M, cm.M(10.0f), cm.M(10.0f), this.I);
            Drawable drawable = this.t;
            if (drawable != null) {
                drawable.setBounds(cm.M(5.0f) + ((int) this.M.left), ((int) this.M.centerY()) - cm.M(6.96f), cm.M(21.24f) + ((int) this.M.left), cm.M(6.96f) + ((int) this.M.centerY()));
                this.t.draw(canvas2);
            }
            String str = this.u;
            float centerX = this.M.centerX();
            if (this.U) {
                f = 8.0f;
            } else {
                f = 0.0f;
            }
            float M5 = centerX + cm.M(f);
            float centerY = this.M.centerY() + cm.M(4.0f);
            if (this.U) {
                textPaint = this.C;
            } else {
                textPaint = this.B;
            }
            canvas2.drawText(str, M5, centerY, textPaint);
            canvas2.restore();
            canvas2.translate(0.0f, cm.M(128.0f));
            int M6 = cm.M(128.0f) + i;
            canvas2.save();
            canvas2.translate(this.v / 2.0f, 0.0f);
            this.w.draw(canvas2);
            canvas2.translate(0.0f, this.p);
            float f8 = 6.0f;
            if (this.x != null) {
                canvas2.restore();
                canvas2.save();
                float M7 = (this.p + this.m) - cm.M(6.0f);
                float f9 = this.l / 2.0f;
                canvas2.drawText(this.o, f9, M7, this.F);
                f2 = 16.0f;
                canvas2.drawLine(cm.M(17.0f), M7 - cm.M(4.0f), (f9 - (this.n / 2.0f)) - cm.M(6.0f), M7 - cm.M(4.0f), this.G);
                canvas2 = canvas;
                canvas2.drawLine(cm.M(6.0f) + (this.n / 2.0f) + f9, M7 - cm.M(4.0f), this.l - cm.M(16.0f), M7 - cm.M(4.0f), this.G);
                canvas2.translate((this.l - this.x.getWidth()) / 2.0f, this.p);
                this.x.draw(canvas2);
                canvas2.restore();
                canvas2.save();
                canvas2.translate(this.v / 2.0f, this.m + this.p);
            } else {
                f2 = 16.0f;
            }
            this.y.draw(canvas2);
            canvas2.restore();
            canvas2.translate(0.0f, cm.M(6.0f) + this.q);
            int w = le9.w(6.0f, this.q, M6);
            int i7 = 0;
            int i8 = 0;
            while (true) {
                boolean[] zArr = this.j;
                if (i7 >= zArr.length) {
                    break;
                } else if (zArr[i7]) {
                    canvas2.save();
                    int i9 = i7;
                    float f10 = 0.0f;
                    while (true) {
                        f4 = f8;
                        f10 += this.g[i9] + cm.M(40.0f);
                        i9++;
                        boolean[] zArr2 = this.j;
                        if (i9 >= zArr2.length || this.h[i9] || !zArr2[i9]) {
                            break;
                        }
                        f8 = f4;
                    }
                    float f11 = f5 - (f10 / 2.0f);
                    canvas2.translate(f11, 0.0f);
                    int i10 = ((int) f11) + M;
                    int i11 = i7;
                    while (true) {
                        TLRPC.Chat chat = this.f[i11];
                        if (this.T.T3()) {
                            u0 = j6c.u0(j6c.Ib, f6cVar);
                        } else {
                            int F = dg2.F(chat);
                            if (F < 7) {
                                u0 = j6c.u0(j6c.l8[F], f6cVar);
                            } else {
                                vo7 vo7Var = ep7.s1(ztc.w0).K3;
                                if (vo7Var == null) {
                                    d = null;
                                } else {
                                    d = vo7Var.d(F);
                                }
                                if (d != null) {
                                    u0 = d.e(i4, f6cVar);
                                } else {
                                    u0 = j6c.u0(j6c.l8[i4], f6cVar);
                                }
                            }
                        }
                        int i12 = this.V;
                        if (i12 >= 0 && i12 == i11) {
                            i3 = u0;
                        } else {
                            i3 = i8;
                        }
                        this.D.setColor(u0);
                        this.J.setColor(u0);
                        this.J.setAlpha(25);
                        this.a[i11].g(canvas2);
                        CharSequence charSequence = this.e[i11];
                        int i13 = i10;
                        canvas2.drawText(charSequence, 0, charSequence.length(), cm.M(30.0f), cm.M(f2), this.D);
                        this.N.set(0.0f, 0.0f, this.g[i11] + cm.M(40.0f), cm.M(24.0f));
                        canvas2.drawRoundRect(this.N, cm.M(12.0f), cm.M(12.0f), this.J);
                        float f12 = i13;
                        this.i[i11].set(i13, w, (int) (this.N.width() + f12), cm.M(24.0f) + w);
                        canvas2.translate(this.N.width() + cm.M(f4), 0.0f);
                        i10 = (int) (this.N.width() + cm.M(f4) + f12);
                        i11++;
                        boolean[] zArr3 = this.j;
                        if (i11 >= zArr3.length || this.h[i11] || !zArr3[i11]) {
                            break;
                        }
                        i8 = i3;
                        i4 = 0;
                    }
                    canvas2.restore();
                    canvas2.translate(0.0f, cm.M(30.0f));
                    w += cm.M(30.0f);
                    i7 = i11;
                    i8 = i3;
                    i4 = 0;
                    f8 = f4;
                } else {
                    i7++;
                    i4 = 0;
                }
            }
            float f13 = f8;
            if (this.A != null) {
                canvas2.save();
                canvas2.translate((this.l - this.A.getWidth()) / 2.0f, cm.M(4.0f));
                this.A.draw(canvas2);
                canvas2.restore();
                canvas2.translate(0.0f, this.s);
            }
            canvas2.translate(0.0f, cm.M(f13));
            canvas2.save();
            canvas2.translate(this.v / 2.0f, 0.0f);
            this.z.draw(canvas2);
            canvas2.restore();
            canvas2.restore();
            if (this.V >= 0) {
                if (j6c.I.o()) {
                    f3 = 0.12f;
                } else {
                    f3 = 0.1f;
                }
                int p1 = j6c.p1(f3, i8);
                if (this.R != p1) {
                    w2a w2aVar2 = this.S;
                    this.R = p1;
                    j6c.F1(w2aVar2, p1, true);
                }
                this.S.setBounds(this.i[this.V]);
                this.S.setCallback(bf2Var);
            }
        }
    }

    public final void c(boolean z) {
        w2a w2aVar;
        ug7 ug7Var = this.T;
        if (ug7Var != null && ug7Var.z3() && (w2aVar = this.S) != null) {
            bf2 bf2Var = this.c;
            if (z) {
                w2aVar.setCallback(new lo(this, (byte) 5));
                this.S.setState(this.Q);
                bf2Var.invalidate();
                return;
            }
            w2aVar.setState(StateSet.NOTHING);
            bf2Var.invalidate();
        }
    }

    public final void d(int i, int i2, ug7 ug7Var) {
        float f;
        boolean z;
        float f2;
        TLRPC.Document document;
        boolean z2;
        String str;
        boolean z3;
        int M;
        TLRPC.Peer peer;
        String str2;
        StaticLayout staticLayout;
        StaticLayout staticLayout2;
        StaticLayout staticLayout3;
        int i3;
        String str3;
        boolean z4;
        String str4;
        this.T = null;
        this.w = null;
        this.x = null;
        this.y = null;
        this.z = null;
        this.A = null;
        boolean z5 = false;
        this.k = 0;
        this.l = 0;
        this.m = 0;
        this.n = 0.0f;
        if (ug7Var.z3()) {
            this.T = ug7Var;
            float f3 = 12.0f;
            boolean z6 = true;
            if (this.B == null) {
                this.B = new TextPaint(1);
                this.C = new TextPaint(1);
                this.D = new TextPaint(1);
                this.E = new TextPaint(1);
                this.F = new TextPaint(1);
                this.G = new Paint(1);
                this.H = new TextPaint(1);
                this.I = new Paint(1);
                this.J = new Paint(1);
                this.K = new Paint();
                this.L = new Paint();
                this.M = new RectF();
                this.N = new RectF();
                this.O = new Rect();
                this.P = new Rect();
                this.Q = new int[]{16842910, 16842919};
                this.e = new CharSequence[10];
                this.f = new TLRPC.Chat[10];
                this.g = new float[10];
                this.h = new boolean[10];
                this.i = new Rect[10];
                ImageReceiver imageReceiver = new ImageReceiver(this.c);
                this.d = imageReceiver;
                imageReceiver.C1 = true;
                Paint paint = this.L;
                PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
                paint.setXfermode(new PorterDuffXfermode(mode));
                this.B.setTypeface(cm.o());
                this.B.setXfermode(new PorterDuffXfermode(mode));
                this.B.setTextSize(cm.M(12.0f));
                TextPaint textPaint = this.B;
                Paint.Align align = Paint.Align.CENTER;
                textPaint.setTextAlign(align);
                this.C.setTypeface(cm.o());
                this.C.setTextSize(cm.M(12.0f));
                this.C.setTextAlign(align);
                this.C.setColor(-1);
                this.D.setTypeface(cm.o());
                this.D.setTextSize(cm.M(13.0f));
                this.H.setTextSize(cm.M(13.0f));
                this.E.setTextSize(cm.M(14.0f));
                this.F.setTextSize(cm.M(14.0f));
                this.F.setTextAlign(align);
            }
            float f4 = 18.0f;
            if (this.a == null) {
                this.a = new ImageReceiver[10];
                this.b = new ld0[10];
                this.j = new boolean[10];
                int i4 = 0;
                while (true) {
                    ImageReceiver[] imageReceiverArr = this.a;
                    if (i4 >= imageReceiverArr.length) {
                        break;
                    }
                    imageReceiverArr[i4] = new ImageReceiver(this.c);
                    ImageReceiver imageReceiver2 = this.a[i4];
                    imageReceiver2.C1 = true;
                    imageReceiver2.p0(cm.M(12.0f));
                    this.b[i4] = new ld0((f6c) null);
                    this.b[i4].s(cm.M(18.0f));
                    this.i[i4] = new Rect();
                    i4++;
                }
            }
            TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway = (TLRPC.TL_messageMediaGiveaway) ug7Var.k.media;
            String str5 = ztc.h(ztc.w0).f0;
            int i5 = ztc.w0;
            if (str5 == null) {
                l47.d0(i5).B();
                f = 12.0f;
                z = true;
                f2 = 18.0f;
            } else {
                TLRPC.TL_messages_stickerSet q0 = l47.d0(i5).q0(str5);
                if (q0 == null) {
                    q0 = l47.d0(ztc.w0).o0(str5);
                }
                if (q0 != null) {
                    String str6 = (String) Y.get(Integer.valueOf(tL_messageMediaGiveaway.months));
                    ArrayList<TLRPC.TL_stickerPack> arrayList = q0.packs;
                    int size = arrayList.size();
                    document = null;
                    int i6 = 0;
                    while (true) {
                        if (i6 < size) {
                            TLRPC.TL_stickerPack tL_stickerPack = arrayList.get(i6);
                            i6++;
                            TLRPC.TL_stickerPack tL_stickerPack2 = tL_stickerPack;
                            f = f3;
                            if (Objects.equals(tL_stickerPack2.emoticon, str6)) {
                                ArrayList<Long> arrayList2 = tL_stickerPack2.documents;
                                int size2 = arrayList2.size();
                                f2 = f4;
                                int i7 = z5;
                                while (true) {
                                    if (i7 < size2) {
                                        Long l = arrayList2.get(i7);
                                        int i8 = i7 + 1;
                                        long longValue = l.longValue();
                                        ArrayList<TLRPC.Document> arrayList3 = q0.documents;
                                        int size3 = arrayList3.size();
                                        z = z6;
                                        int i9 = z5;
                                        while (true) {
                                            if (i9 < size3) {
                                                TLRPC.Document document2 = arrayList3.get(i9);
                                                int i10 = i9 + 1;
                                                TLRPC.Document document3 = document2;
                                                ArrayList<TLRPC.Document> arrayList4 = arrayList3;
                                                str = str6;
                                                if (document3.id == longValue) {
                                                    document = document3;
                                                    break;
                                                }
                                                str6 = str;
                                                arrayList3 = arrayList4;
                                                i9 = i10;
                                            } else {
                                                str = str6;
                                                break;
                                            }
                                        }
                                        if (document != null) {
                                            break;
                                        }
                                        z6 = z;
                                        str6 = str;
                                        z5 = false;
                                        i7 = i8;
                                    } else {
                                        str = str6;
                                        z = z6;
                                        break;
                                    }
                                }
                            } else {
                                str = str6;
                                z = z6;
                                f2 = f4;
                            }
                            if (document != null) {
                                break;
                            }
                            f3 = f;
                            f4 = f2;
                            z6 = z;
                            str6 = str;
                            z5 = false;
                        } else {
                            f = f3;
                            z = z6;
                            f2 = f4;
                            break;
                        }
                    }
                    if (document == null && !q0.documents.isEmpty()) {
                        z5 = false;
                        document = q0.documents.get(0);
                    } else {
                        z5 = false;
                    }
                } else {
                    f = 12.0f;
                    z = true;
                    f2 = 18.0f;
                    document = null;
                }
                if (document != null) {
                    oyb d = av3.d(document.thumbs, j6c.W6, 0.2f, z5);
                    if (d != null) {
                        d.d = 512;
                        d.e = 512;
                    }
                    this.d.c0(qy5.b(document), "160_160_firstframe", d, "tgs", q0, 1);
                } else {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = q0;
                    l47 d0 = l47.d0(ztc.w0);
                    if (tL_messages_stickerSet == null) {
                        z2 = z;
                    } else {
                        z2 = false;
                    }
                    d0.e1(str5, false, z2);
                }
            }
            TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway2 = (TLRPC.TL_messageMediaGiveaway) ug7Var.k.media;
            if ((tL_messageMediaGiveaway2.flags & 32) != 0) {
                z3 = z;
            } else {
                z3 = false;
            }
            this.U = z3;
            int size4 = tL_messageMediaGiveaway2.channels.size();
            ImageReceiver[] imageReceiverArr2 = this.a;
            if (imageReceiverArr2.length < size4) {
                int length = imageReceiverArr2.length;
                this.a = (ImageReceiver[]) Arrays.copyOf(imageReceiverArr2, size4);
                this.b = (ld0[]) Arrays.copyOf(this.b, size4);
                this.j = Arrays.copyOf(this.j, size4);
                this.e = (CharSequence[]) Arrays.copyOf(this.e, size4);
                this.g = Arrays.copyOf(this.g, size4);
                this.h = Arrays.copyOf(this.h, size4);
                this.i = (Rect[]) Arrays.copyOf(this.i, size4);
                this.f = (TLRPC.Chat[]) Arrays.copyOf(this.f, size4);
                int i11 = length - 1;
                while (i11 < size4) {
                    this.a[i11] = new ImageReceiver(this.c);
                    ImageReceiver imageReceiver3 = this.a[i11];
                    imageReceiver3.C1 = z;
                    imageReceiver3.p0(cm.M(f));
                    this.b[i11] = new ld0((f6c) null);
                    this.b[i11].s(cm.M(f2));
                    this.i[i11] = new Rect();
                    i11++;
                    z = true;
                }
            }
            int M2 = cm.M(148.0f);
            if (cm.R1()) {
                M = cm.R0() - cm.M(80.0f);
            } else {
                M = i - cm.M(80.0f);
            }
            int i12 = M;
            ep7 s1 = ep7.s1(ztc.w0);
            boolean q3 = ug7.q3(ug7Var.k);
            TLRPC.Message message = ug7Var.k;
            if (q3) {
                peer = message.fwd_from.from_id;
            } else {
                peer = message.peer_id;
            }
            boolean V = dg2.V(s1.M0(Long.valueOf(-ug7.C1(peer))));
            SpannableStringBuilder V2 = cm.V2(on6.M0(2131753380, null));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(V2);
            spannableStringBuilder.setSpan(new RelativeSizeSpan(1.05f), 0, V2.length(), 33);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            if (this.U) {
                spannableStringBuilder2.append((CharSequence) cm.V2(on6.H(',', "BoostingStarsGiveawayMsgInfoPlural1", (int) tL_messageMediaGiveaway2.stars)));
                spannableStringBuilder2.append((CharSequence) "\n");
                spannableStringBuilder2.append((CharSequence) cm.V2(on6.G(tL_messageMediaGiveaway2.quantity, "BoostingStarsGiveawayMsgInfoPlural2", new Object[0])));
            } else {
                spannableStringBuilder2.append((CharSequence) cm.V2(on6.H(',', "BoostingGiveawayMsgInfoPlural1", tL_messageMediaGiveaway2.quantity)));
                spannableStringBuilder2.append((CharSequence) "\n");
                spannableStringBuilder2.append((CharSequence) cm.V2(on6.G(tL_messageMediaGiveaway2.quantity, "BoostingGiveawayMsgInfoPlural2", on6.G(tL_messageMediaGiveaway2.months, "BoldMonths", new Object[0]))));
            }
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
            spannableStringBuilder3.append((CharSequence) spannableStringBuilder2);
            spannableStringBuilder3.append((CharSequence) "\n\n");
            spannableStringBuilder3.setSpan(new RelativeSizeSpan(0.4f), spannableStringBuilder3.length() - 1, spannableStringBuilder3.length(), 33);
            SpannableStringBuilder V22 = cm.V2(on6.M0(2131753397, "BoostingGiveawayMsgParticipants"));
            spannableStringBuilder3.append((CharSequence) V22);
            spannableStringBuilder3.setSpan(new RelativeSizeSpan(1.05f), spannableStringBuilder2.length() + 2, V22.length() + spannableStringBuilder2.length() + 2, 33);
            spannableStringBuilder3.append((CharSequence) "\n");
            if (tL_messageMediaGiveaway2.only_new_subscribers) {
                if (V) {
                    str4 = "BoostingGiveawayMsgNewSubsPlural";
                } else {
                    str4 = "BoostingGiveawayMsgNewSubsGroupPlural";
                }
                spannableStringBuilder3.append((CharSequence) on6.G(tL_messageMediaGiveaway2.channels.size(), str4, new Object[0]));
            } else {
                if (V) {
                    str2 = "BoostingGiveawayMsgAllSubsPlural";
                } else {
                    str2 = "BoostingGiveawayMsgAllSubsGroupPlural";
                }
                spannableStringBuilder3.append((CharSequence) on6.G(tL_messageMediaGiveaway2.channels.size(), str2, new Object[0]));
            }
            SpannableStringBuilder V23 = cm.V2(on6.M0(2131753155, "BoostingWinnersDate"));
            SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(V23);
            spannableStringBuilder4.setSpan(new RelativeSizeSpan(1.05f), 0, V23.length(), 33);
            Date date = new Date(tL_messageMediaGiveaway2.until_date * 1000);
            String format = on6.D0().r0().format(date);
            String format2 = on6.D0().o0().format(date);
            spannableStringBuilder4.append((CharSequence) "\n");
            spannableStringBuilder4.append((CharSequence) on6.a0("formatDateAtTime", null, 2131742202, format, format2));
            TextPaint textPaint2 = this.E;
            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            this.w = gib.c(spannableStringBuilder, textPaint2, i12, alignment, cm.M(2.0f), truncateAt, i12, 10, true);
            this.y = gib.c(spannableStringBuilder3, this.E, i12, alignment, cm.M(2.0f), truncateAt, i12, 10, true);
            this.z = gib.c(spannableStringBuilder4, this.E, i12, alignment, cm.M(3.0f), truncateAt, i12, 10, true);
            int i13 = 0;
            for (int i14 = 0; i14 < this.w.getLineCount(); i14++) {
                i13 = (int) Math.max(i13, Math.ceil(this.w.getLineWidth(i14)));
            }
            for (int i15 = 0; i15 < this.y.getLineCount(); i15++) {
                i13 = (int) Math.max(i13, Math.ceil(this.y.getLineWidth(i15)));
            }
            for (int i16 = 0; i16 < this.z.getLineCount(); i16++) {
                i13 = (int) Math.max(i13, Math.ceil(this.z.getLineWidth(i16)));
            }
            if (i13 < cm.M(180.0f)) {
                i13 = cm.M(180.0f);
            }
            int i17 = i13;
            String str7 = tL_messageMediaGiveaway2.prize_description;
            if (str7 != null && !str7.isEmpty()) {
                StaticLayout c = gib.c(m14.m(cm.V2(on6.G(tL_messageMediaGiveaway2.quantity, "BoostingGiveawayMsgPrizes", tL_messageMediaGiveaway2.prize_description)), this.H.getFontMetricsInt(), false, null, 0), this.E, i17, Layout.Alignment.ALIGN_CENTER, cm.M(2.0f), TextUtils.TruncateAt.END, i17, 20, true);
                this.x = c;
                this.m = cm.M(22.0f) + c.getLineBottom(c.getLineCount() - 1);
                String M0 = on6.M0(2131753393, null);
                this.o = M0;
                this.n = this.F.measureText(M0, 0, M0.length());
            }
            if (tL_messageMediaGiveaway2.countries_iso2.size() > 0) {
                ArrayList arrayList5 = new ArrayList();
                ArrayList<String> arrayList6 = tL_messageMediaGiveaway2.countries_iso2;
                int size5 = arrayList6.size();
                int i18 = 0;
                while (i18 < size5) {
                    String str8 = arrayList6.get(i18);
                    i18++;
                    String str9 = str8;
                    String displayCountry = new Locale("", str9).getDisplayCountry(Locale.getDefault());
                    String E0 = on6.E0(str9);
                    SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder();
                    if (E0 != null) {
                        spannableStringBuilder5.append((CharSequence) E0).append((CharSequence) " ");
                    }
                    spannableStringBuilder5.append((CharSequence) displayCountry);
                    arrayList5.add(spannableStringBuilder5);
                }
                if (!arrayList5.isEmpty()) {
                    this.A = gib.c(m14.m(cm.V2(on6.a0("BoostingGiveAwayFromCountries", null, 2131753480, TextUtils.join(", ", arrayList5))), this.H.getFontMetricsInt(), false, null, 0), this.H, i17, Layout.Alignment.ALIGN_CENTER, 0.0f, TextUtils.TruncateAt.END, i17, 10, true);
                }
            }
            int max = Math.max(i2, Math.min(cm.M(38.0f) + i17, i12));
            this.v = max - i12;
            float f5 = max;
            float f6 = M2;
            float f7 = f6 / 2.0f;
            this.d.h0((f5 / 2.0f) - f7, cm.M(42.0f) - f7, f6, f6);
            int M3 = cm.M(5.0f) + this.w.getLineBottom(staticLayout.getLineCount() - 1);
            this.p = M3;
            this.q = this.y.getLineBottom(staticLayout2.getLineCount() - 1) + M3 + this.m;
            this.r = this.z.getLineBottom(staticLayout3.getLineCount() - 1);
            StaticLayout staticLayout4 = this.A;
            if (staticLayout4 != null) {
                i3 = staticLayout4.getLineBottom(staticLayout4.getLineCount() - 1) + cm.M(f);
            } else {
                i3 = 0;
            }
            this.s = i3;
            int i19 = this.k + this.q + i3 + this.r;
            this.k = i19;
            this.k = cm.M(128.0f) + i19;
            this.l = max;
            if (this.U) {
                if (this.t == null) {
                    this.t = y40.e(a.b, 2131231129);
                }
                str3 = on6.E((int) tL_messageMediaGiveaway2.stars, ',');
                this.u = str3;
            } else {
                this.t = null;
                str3 = "x" + tL_messageMediaGiveaway2.quantity;
                this.u = str3;
            }
            this.B.getTextBounds(str3, 0, str3.length(), this.O);
            if (tL_messageMediaGiveaway2.stars != 0) {
                Rect rect = this.O;
                rect.right = cm.M(20.0f) + rect.right;
            }
            Arrays.fill(this.j, false);
            this.k = cm.M(30.0f) + this.k;
            ArrayList arrayList7 = new ArrayList(tL_messageMediaGiveaway2.channels.size());
            ArrayList<Long> arrayList8 = tL_messageMediaGiveaway2.channels;
            int size6 = arrayList8.size();
            int i20 = 0;
            while (i20 < size6) {
                Long l2 = arrayList8.get(i20);
                i20++;
                Long l3 = l2;
                if (ep7.s1(ztc.w0).M0(l3) != null) {
                    arrayList7.add(l3);
                }
            }
            float f8 = 0.0f;
            for (int i21 = 0; i21 < arrayList7.size(); i21++) {
                Long l4 = (Long) arrayList7.get(i21);
                long longValue2 = l4.longValue();
                TLRPC.Chat M02 = ep7.s1(ztc.w0).M0(l4);
                if (M02 != null) {
                    this.j[i21] = true;
                    this.f[i21] = M02;
                    this.e[i21] = TextUtils.ellipsize(m14.m(M02.title, this.D.getFontMetricsInt(), false, null, 0), this.D, 0.8f * f5, TextUtils.TruncateAt.END);
                    float[] fArr = this.g;
                    TextPaint textPaint3 = this.D;
                    CharSequence charSequence = this.e[i21];
                    fArr[i21] = textPaint3.measureText(charSequence, 0, charSequence.length());
                    float M4 = this.g[i21] + cm.M(40.0f);
                    f8 += M4;
                    boolean[] zArr = this.h;
                    if (i21 > 0) {
                        if (f8 > 0.9f * f5) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        zArr[i21] = z4;
                        if (z4) {
                            this.k = cm.M(30.0f) + this.k;
                            f8 = M4;
                        }
                    } else {
                        zArr[i21] = false;
                    }
                    this.b[i21].p(M02);
                    this.a[i21].T(M02, this.b[i21], null);
                    this.a[i21].h0(0.0f, 0.0f, cm.M(24.0f), cm.M(24.0f));
                } else {
                    this.f[i21] = null;
                    this.j[i21] = false;
                    this.e[i21] = "";
                    this.h[i21] = false;
                    this.g[i21] = cm.M(20.0f);
                    this.b[i21].j(longValue2, "", "", null);
                }
            }
        }
    }
}
