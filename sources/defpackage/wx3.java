package defpackage;

import android.graphics.PointF;
import android.text.SpannableString;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;
public final class wx3 {
    public final long A;
    public final ArrayList B;
    public final ArrayList C;
    public final String D;
    public final c27 E;
    public final int F;
    public boolean G;
    public int H;
    public long I;
    public long J;
    public long K;
    public long L;
    public final boolean M;
    public final TLRPC.TL_error N;
    public final String O;
    public final TLRPC.InputDocument P;
    public final String Q;
    public final String R;
    public final long S;
    public final long T;
    public final float U;
    public final float V;
    public final float W;
    public final String X;
    public final String Y;
    public final long Z;
    public long a;
    public final long a0;
    public final long b;
    public final float b0;
    public final String c;
    public final float c0;
    public final String d;
    public final float d0;
    public final boolean e;
    public final float e0;
    public final String f;
    public final TLRPC.InputPeer f0;
    public final boolean g;
    public final long g0;
    public final boolean h;
    public final String h0;
    public final long i;
    public final TLRPC.InputMedia i0;
    public final long j;
    public final rp2 j0;
    public final int k;
    public final ArrayList k0;
    public final int l;
    public final int m;
    public final int n;
    public final s17 o;
    public final int p;
    public final int q;
    public final long r;
    public final float[] s;
    public final int t;
    public final int u;
    public final String v;
    public final ArrayList w;
    public final ArrayList x;
    public final String y;
    public final String z;

    public wx3(NativeByteBuffer nativeByteBuffer) {
        int readInt32;
        this.s = new float[9];
        this.x = new ArrayList();
        this.V = 1.0f;
        this.W = 1.0f;
        this.d0 = 1.0f;
        this.e0 = 1.0f;
        if (nativeByteBuffer.readInt32(true) == -1318387531) {
            this.b = nativeByteBuffer.readInt64(true);
            String readString = nativeByteBuffer.readString(true);
            this.c = readString;
            if (readString != null && readString.length() == 0) {
                this.c = null;
            }
            this.e = nativeByteBuffer.readBool(true);
            String readString2 = nativeByteBuffer.readString(true);
            this.f = readString2;
            if (readString2 != null && readString2.length() == 0) {
                this.f = null;
            }
            this.g = nativeByteBuffer.readBool(true);
            this.h = nativeByteBuffer.readBool(true);
            this.i = nativeByteBuffer.readInt64(true);
            this.j = nativeByteBuffer.readInt64(true);
            this.k = nativeByteBuffer.readInt32(true);
            this.l = nativeByteBuffer.readInt32(true);
            this.m = nativeByteBuffer.readInt32(true);
            this.n = nativeByteBuffer.readInt32(true);
            this.p = nativeByteBuffer.readInt32(true);
            this.q = nativeByteBuffer.readInt32(true);
            this.r = nativeByteBuffer.readInt64(true);
            int i = 0;
            while (true) {
                float[] fArr = this.s;
                if (i >= fArr.length) {
                    break;
                }
                fArr[i] = nativeByteBuffer.readFloat(true);
                i++;
            }
            this.t = nativeByteBuffer.readInt32(true);
            this.u = nativeByteBuffer.readInt32(true);
            String readString3 = nativeByteBuffer.readString(true);
            this.v = readString3;
            if (readString3 != null && readString3.length() == 0) {
                this.v = null;
            }
            if (nativeByteBuffer.readInt32(true) == 481674261) {
                int readInt322 = nativeByteBuffer.readInt32(true);
                for (int i2 = 0; i2 < readInt322; i2++) {
                    if (this.w == null) {
                        this.w = new ArrayList();
                    }
                    this.w.add(TLRPC.MessageEntity.TLdeserialize(nativeByteBuffer, nativeByteBuffer.readInt32(true), true));
                }
                if (nativeByteBuffer.readInt32(true) == 481674261) {
                    int readInt323 = nativeByteBuffer.readInt32(true);
                    this.x.clear();
                    for (int i3 = 0; i3 < readInt323; i3++) {
                        this.x.add(TLRPC.InputPrivacyRule.TLdeserialize(nativeByteBuffer, nativeByteBuffer.readInt32(true), true));
                    }
                    nativeByteBuffer.readBool(true);
                    String readString4 = nativeByteBuffer.readString(true);
                    this.y = readString4;
                    if (readString4 != null && readString4.length() == 0) {
                        this.y = null;
                    }
                    this.A = nativeByteBuffer.readInt64(true);
                    if (nativeByteBuffer.readInt32(true) == 481674261) {
                        int readInt324 = nativeByteBuffer.readInt32(true);
                        for (int i4 = 0; i4 < readInt324; i4++) {
                            if (this.B == null) {
                                this.B = new ArrayList();
                            }
                            this.B.add(new l0d(nativeByteBuffer, true, true));
                        }
                        if (nativeByteBuffer.readInt32(true) == 481674261) {
                            int readInt325 = nativeByteBuffer.readInt32(true);
                            for (int i5 = 0; i5 < readInt325; i5++) {
                                if (this.C == null) {
                                    this.C = new ArrayList();
                                }
                                this.C.add(TLRPC.InputDocument.TLdeserialize(nativeByteBuffer, nativeByteBuffer.readInt32(true), true));
                            }
                            String readString5 = nativeByteBuffer.readString(true);
                            this.D = readString5;
                            if (readString5 != null && readString5.length() == 0) {
                                this.D = null;
                            }
                            int readInt326 = nativeByteBuffer.readInt32(true);
                            if (readInt326 == 1450380236) {
                                this.E = null;
                            } else if (readInt326 == -1318387530) {
                                c27 c27Var = new c27();
                                this.E = c27Var;
                                c27Var.a = nativeByteBuffer.readFloat(true);
                                c27Var.b = nativeByteBuffer.readFloat(true);
                                c27Var.c = nativeByteBuffer.readFloat(true);
                                c27Var.d = nativeByteBuffer.readFloat(true);
                                c27Var.e = nativeByteBuffer.readFloat(true);
                                c27Var.f = nativeByteBuffer.readFloat(true);
                                c27Var.g = nativeByteBuffer.readFloat(true);
                                c27Var.h = nativeByteBuffer.readInt32(true);
                                c27Var.i = nativeByteBuffer.readInt32(true);
                                c27Var.j = nativeByteBuffer.readFloat(true);
                                c27Var.k = nativeByteBuffer.readFloat(true);
                                c27Var.l = nativeByteBuffer.readFloat(true);
                                c27Var.m = nativeByteBuffer.readFloat(true);
                                c27Var.n = nativeByteBuffer.readInt32(true);
                                c27Var.o = nativeByteBuffer.readFloat(true);
                                y35 y35Var = c27Var.p;
                                ((tp8) y35Var.b).c(nativeByteBuffer);
                                ((tp8) y35Var.c).c(nativeByteBuffer);
                                ((tp8) y35Var.d).c(nativeByteBuffer);
                                ((tp8) y35Var.e).c(nativeByteBuffer);
                                c27Var.q = nativeByteBuffer.readFloat(true);
                                if (nativeByteBuffer.readInt32(true) == 1450380236) {
                                    c27Var.r = null;
                                } else {
                                    PointF pointF = c27Var.r;
                                    if (pointF == null) {
                                        pointF = new PointF();
                                        c27Var.r = pointF;
                                    }
                                    pointF.x = nativeByteBuffer.readFloat(true);
                                    c27Var.r.y = nativeByteBuffer.readFloat(true);
                                }
                                c27Var.s = nativeByteBuffer.readFloat(true);
                                c27Var.t = nativeByteBuffer.readFloat(true);
                            }
                            if (nativeByteBuffer.remaining() >= 4) {
                                this.F = nativeByteBuffer.readInt32(true);
                            }
                            if (nativeByteBuffer.remaining() > 0) {
                                if (nativeByteBuffer.readInt32(true) == 481674261) {
                                    nativeByteBuffer.readInt32(true);
                                } else {
                                    jr4.h("Vector magic in StoryDraft parse error (5)");
                                    throw null;
                                }
                            }
                            if (nativeByteBuffer.remaining() > 0) {
                                this.G = nativeByteBuffer.readBool(true);
                                this.H = nativeByteBuffer.readInt32(true);
                                this.I = nativeByteBuffer.readInt64(true);
                                this.L = nativeByteBuffer.readInt64(true);
                                this.K = nativeByteBuffer.readInt64(true);
                                this.J = nativeByteBuffer.readInt64(true);
                            }
                            if (nativeByteBuffer.remaining() > 0) {
                                String readString6 = nativeByteBuffer.readString(true);
                                this.z = readString6;
                                if (readString6 != null && readString6.length() == 0) {
                                    this.z = null;
                                }
                            }
                            if (nativeByteBuffer.remaining() > 0) {
                                this.M = nativeByteBuffer.readBool(true);
                                int readInt327 = nativeByteBuffer.readInt32(true);
                                if (readInt327 == 1450380236) {
                                    this.N = null;
                                } else {
                                    this.N = TLRPC.TL_error.TLdeserialize(nativeByteBuffer, readInt327, true);
                                }
                                this.d = nativeByteBuffer.readString(true);
                            }
                            if (nativeByteBuffer.remaining() > 0 && nativeByteBuffer.readInt32(true) == -1739392570) {
                                this.O = nativeByteBuffer.readString(true);
                                if (nativeByteBuffer.readInt32(true) == -1222740358) {
                                    this.Q = nativeByteBuffer.readString(true);
                                }
                                if (nativeByteBuffer.readInt32(true) == -1222740358) {
                                    this.R = nativeByteBuffer.readString(true);
                                }
                                this.S = nativeByteBuffer.readInt64(true);
                                this.T = nativeByteBuffer.readInt64(true);
                                this.U = nativeByteBuffer.readFloat(true);
                                this.V = nativeByteBuffer.readFloat(true);
                                this.W = nativeByteBuffer.readFloat(true);
                            }
                            if (nativeByteBuffer.remaining() > 0) {
                                this.f0 = TLRPC.InputPeer.TLdeserialize(nativeByteBuffer, nativeByteBuffer.readInt32(true), true);
                            }
                            if (nativeByteBuffer.remaining() > 0 && nativeByteBuffer.readInt32(true) == 884090137) {
                                this.X = nativeByteBuffer.readString(true);
                                this.Z = nativeByteBuffer.readInt64(true);
                                this.a0 = nativeByteBuffer.readInt64(true);
                                this.b0 = nativeByteBuffer.readFloat(true);
                                this.c0 = nativeByteBuffer.readFloat(true);
                                this.d0 = nativeByteBuffer.readFloat(true);
                            }
                            if (nativeByteBuffer.remaining() > 0) {
                                this.e0 = nativeByteBuffer.readFloat(true);
                            }
                            if (nativeByteBuffer.remaining() > 0) {
                                this.g0 = nativeByteBuffer.readInt64(true);
                                this.h0 = nativeByteBuffer.readString(true);
                                int readInt328 = nativeByteBuffer.readInt32(true);
                                if (readInt328 != 1450380236) {
                                    this.i0 = TLRPC.InputMedia.TLdeserialize(nativeByteBuffer, readInt328, true);
                                }
                            }
                            if (nativeByteBuffer.remaining() > 0 && nativeByteBuffer.readInt32(true) == -559038737) {
                                this.j0 = new rp2(nativeByteBuffer.readString(true));
                                this.k0 = new ArrayList();
                                for (int i6 = 0; i6 < this.j0.e.size(); i6++) {
                                    m0d m0dVar = new m0d();
                                    m0dVar.readParams(nativeByteBuffer, true);
                                    m0dVar.r = (qp2) this.j0.e.get(i6);
                                    this.k0.add(m0dVar);
                                }
                            }
                            if (nativeByteBuffer.remaining() > 0 && nativeByteBuffer.readInt32(true) == 1151577037) {
                                s17 s17Var = new s17();
                                this.o = s17Var;
                                s17Var.readParams(nativeByteBuffer, true);
                            }
                            if (nativeByteBuffer.remaining() > 0 && (readInt32 = nativeByteBuffer.readInt32(true)) == 448771445) {
                                this.P = TLRPC.InputDocument.TLdeserialize(nativeByteBuffer, readInt32, true);
                                return;
                            }
                            return;
                        }
                        jr4.h("Vector magic in StoryDraft parse error (4)");
                        throw null;
                    }
                    jr4.h("Vector magic in StoryDraft parse error (3)");
                    throw null;
                }
                jr4.h("Vector magic in StoryDraft parse error (2)");
                throw null;
            }
            jr4.h("Vector magic in StoryDraft parse error (1)");
            throw null;
        }
        jr4.h("StoryDraft parse error");
        throw null;
    }

    public final bsb a() {
        bsb bsbVar = new bsb();
        bsbVar.b = this.a;
        bsbVar.c = true;
        bsbVar.d = this.b;
        String str = this.c;
        if (!TextUtils.isEmpty(str)) {
            bsbVar.O0 = new File(str);
        }
        String str2 = this.d;
        if (!TextUtils.isEmpty(str2)) {
            bsbVar.N0 = new File(str2);
        }
        bsbVar.K = this.e;
        String str3 = this.f;
        if (str3 != null) {
            bsbVar.L = new File(str3);
        }
        bsbVar.M = this.g;
        bsbVar.Y = this.h;
        long j = this.r;
        bsbVar.h0 = j;
        if (j > 0) {
            float f = (float) j;
            bsbVar.Z = ((float) this.i) / f;
            bsbVar.a0 = ((float) this.j) / f;
        } else {
            bsbVar.Z = 0.0f;
            bsbVar.a0 = 1.0f;
        }
        bsbVar.Q = this.k;
        bsbVar.R = this.l;
        bsbVar.k0 = this.m;
        bsbVar.l0 = this.n;
        bsbVar.m0 = this.o;
        bsbVar.i0 = this.p;
        bsbVar.j0 = this.q;
        bsbVar.n0.setValues(this.s);
        bsbVar.A0 = this.t;
        bsbVar.B0 = this.u;
        ArrayList arrayList = null;
        String str4 = this.v;
        int i = 0;
        if (str4 != null) {
            SpannableString spannableString = new SpannableString(str4);
            if (l8c.i2 == null) {
                l8c.N();
            }
            CharSequence m = u24.m(spannableString, l8c.i2.getFontMetricsInt(), true, null, 0);
            fi7.b(m, this.w, true, false, true, false, 0);
            bsbVar.C0 = fi7.O5(m, this.w, l8c.i2.getFontMetricsInt(), false);
        } else {
            bsbVar.C0 = "";
        }
        ArrayList arrayList2 = bsbVar.F0;
        arrayList2.clear();
        arrayList2.addAll(this.x);
        String str5 = this.y;
        if (str5 != null) {
            bsbVar.P0 = new File(str5);
        }
        String str6 = this.z;
        if (str6 != null) {
            bsbVar.R0 = new File(str6);
        }
        bsbVar.S0 = this.A;
        bsbVar.T0 = this.B;
        bsbVar.U0 = this.C;
        String str7 = this.D;
        if (str7 != null) {
            bsbVar.Z0 = new File(str7);
        }
        bsbVar.a1 = this.E;
        bsbVar.I0 = this.F;
        bsbVar.g = this.G;
        bsbVar.f = this.H;
        bsbVar.e = this.I;
        bsbVar.J = this.L;
        bsbVar.I = this.K;
        bsbVar.H = this.J;
        bsbVar.w = this.M;
        bsbVar.x = this.N;
        bsbVar.y = this.O;
        bsbVar.z = this.P;
        bsbVar.A = this.Q;
        bsbVar.B = this.R;
        bsbVar.C = this.S;
        bsbVar.D = this.T;
        bsbVar.E = this.U;
        bsbVar.F = this.V;
        bsbVar.G = this.W;
        String str8 = this.X;
        if (str8 != null) {
            bsbVar.o0 = new File(str8);
        }
        bsbVar.p0 = this.Y;
        bsbVar.q0 = this.Z;
        bsbVar.r0 = this.a0;
        bsbVar.s0 = this.b0;
        bsbVar.t0 = this.c0;
        bsbVar.u0 = this.d0;
        bsbVar.P = this.e0;
        bsbVar.v0 = this.f0;
        bsbVar.J0 = this.g0;
        bsbVar.K0 = this.h0;
        bsbVar.L0 = this.i0;
        bsbVar.S = this.j0;
        int i2 = m0d.C;
        ArrayList arrayList3 = this.k0;
        if (arrayList3 != null) {
            arrayList = new ArrayList();
            int size = arrayList3.size();
            while (i < size) {
                Object obj = arrayList3.get(i);
                i++;
                m0d m0dVar = (m0d) obj;
                bsb bsbVar2 = new bsb();
                bsbVar2.K = m0dVar.b;
                bsbVar2.Y = m0dVar.c;
                bsbVar2.L = new File(m0dVar.d);
                bsbVar2.P = m0dVar.e;
                bsbVar2.U = m0dVar.i;
                bsbVar2.X = m0dVar.f;
                bsbVar2.V = m0dVar.j;
                bsbVar2.W = m0dVar.k;
                bsbVar2.k0 = m0dVar.l;
                bsbVar2.l0 = m0dVar.m;
                bsbVar2.h0 = m0dVar.o;
                arrayList.add(bsbVar2);
            }
        }
        bsbVar.T = arrayList;
        return bsbVar;
    }

    public final void b(NativeByteBuffer nativeByteBuffer) {
        int size;
        int size2;
        int size3;
        int size4;
        ArrayList arrayList;
        nativeByteBuffer.writeInt32(-1318387531);
        nativeByteBuffer.writeInt64(this.b);
        nativeByteBuffer.writeString(this.c);
        nativeByteBuffer.writeBool(this.e);
        nativeByteBuffer.writeString(this.f);
        nativeByteBuffer.writeBool(this.g);
        nativeByteBuffer.writeBool(this.h);
        nativeByteBuffer.writeInt64(this.i);
        nativeByteBuffer.writeInt64(this.j);
        nativeByteBuffer.writeInt32(this.k);
        nativeByteBuffer.writeInt32(this.l);
        nativeByteBuffer.writeInt32(this.m);
        nativeByteBuffer.writeInt32(this.n);
        nativeByteBuffer.writeInt32(this.p);
        nativeByteBuffer.writeInt32(this.q);
        nativeByteBuffer.writeInt64(this.r);
        int i = 0;
        int i2 = 0;
        while (true) {
            float[] fArr = this.s;
            if (i2 >= fArr.length) {
                break;
            }
            nativeByteBuffer.writeFloat(fArr[i2]);
            i2++;
        }
        nativeByteBuffer.writeInt32(this.t);
        nativeByteBuffer.writeInt32(this.u);
        nativeByteBuffer.writeString(this.v);
        nativeByteBuffer.writeInt32(481674261);
        ArrayList arrayList2 = this.w;
        if (arrayList2 == null) {
            size = 0;
        } else {
            size = arrayList2.size();
        }
        nativeByteBuffer.writeInt32(size);
        if (arrayList2 != null) {
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                ((TLRPC.MessageEntity) arrayList2.get(i3)).serializeToStream(nativeByteBuffer);
            }
        }
        nativeByteBuffer.writeInt32(481674261);
        ArrayList arrayList3 = this.x;
        if (arrayList3 == null) {
            size2 = 0;
        } else {
            size2 = arrayList3.size();
        }
        nativeByteBuffer.writeInt32(size2);
        if (arrayList3 != null) {
            for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                ((TLRPC.InputPrivacyRule) arrayList3.get(i4)).serializeToStream(nativeByteBuffer);
            }
        }
        nativeByteBuffer.writeBool(false);
        nativeByteBuffer.writeString(this.y);
        nativeByteBuffer.writeInt64(this.A);
        nativeByteBuffer.writeInt32(481674261);
        ArrayList arrayList4 = this.B;
        if (arrayList4 == null) {
            size3 = 0;
        } else {
            size3 = arrayList4.size();
        }
        nativeByteBuffer.writeInt32(size3);
        if (arrayList4 != null) {
            for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                ((l0d) arrayList4.get(i5)).b(nativeByteBuffer, true);
            }
        }
        nativeByteBuffer.writeInt32(481674261);
        ArrayList arrayList5 = this.C;
        if (arrayList5 == null) {
            size4 = 0;
        } else {
            size4 = arrayList5.size();
        }
        nativeByteBuffer.writeInt32(size4);
        if (arrayList5 != null) {
            for (int i6 = 0; i6 < arrayList5.size(); i6++) {
                ((TLRPC.InputDocument) arrayList5.get(i6)).serializeToStream(nativeByteBuffer);
            }
        }
        String str = "";
        String str2 = this.D;
        if (str2 == null) {
            str2 = "";
        }
        nativeByteBuffer.writeString(str2);
        c27 c27Var = this.E;
        if (c27Var == null) {
            nativeByteBuffer.writeInt32(1450380236);
        } else {
            nativeByteBuffer.writeInt32(-1318387530);
            nativeByteBuffer.writeFloat(c27Var.a);
            nativeByteBuffer.writeFloat(c27Var.b);
            nativeByteBuffer.writeFloat(c27Var.c);
            nativeByteBuffer.writeFloat(c27Var.d);
            nativeByteBuffer.writeFloat(c27Var.e);
            nativeByteBuffer.writeFloat(c27Var.f);
            nativeByteBuffer.writeFloat(c27Var.g);
            nativeByteBuffer.writeInt32(c27Var.h);
            nativeByteBuffer.writeInt32(c27Var.i);
            nativeByteBuffer.writeFloat(c27Var.j);
            nativeByteBuffer.writeFloat(c27Var.k);
            nativeByteBuffer.writeFloat(c27Var.l);
            nativeByteBuffer.writeFloat(c27Var.m);
            nativeByteBuffer.writeInt32(c27Var.n);
            nativeByteBuffer.writeFloat(c27Var.o);
            y35 y35Var = c27Var.p;
            ((tp8) y35Var.b).d(nativeByteBuffer);
            ((tp8) y35Var.c).d(nativeByteBuffer);
            ((tp8) y35Var.d).d(nativeByteBuffer);
            ((tp8) y35Var.e).d(nativeByteBuffer);
            nativeByteBuffer.writeFloat(c27Var.q);
            if (c27Var.r == null) {
                nativeByteBuffer.writeInt32(1450380236);
            } else {
                nativeByteBuffer.writeInt32(-559038737);
                nativeByteBuffer.writeFloat(c27Var.r.x);
                nativeByteBuffer.writeFloat(c27Var.r.y);
            }
            nativeByteBuffer.writeFloat(c27Var.s);
            nativeByteBuffer.writeFloat(c27Var.t);
        }
        nativeByteBuffer.writeInt32(this.F);
        nativeByteBuffer.writeInt32(481674261);
        nativeByteBuffer.writeInt32(0);
        nativeByteBuffer.writeBool(this.G);
        nativeByteBuffer.writeInt32(this.H);
        nativeByteBuffer.writeInt64(this.I);
        nativeByteBuffer.writeInt64(this.L);
        nativeByteBuffer.writeInt64(this.K);
        nativeByteBuffer.writeInt64(this.J);
        nativeByteBuffer.writeString(this.z);
        nativeByteBuffer.writeBool(this.M);
        TLRPC.TL_error tL_error = this.N;
        if (tL_error == null) {
            nativeByteBuffer.writeInt32(1450380236);
        } else {
            tL_error.serializeToStream(nativeByteBuffer);
        }
        nativeByteBuffer.writeString(this.d);
        String str3 = this.O;
        if (str3 == null) {
            nativeByteBuffer.writeInt32(1450380236);
        } else {
            nativeByteBuffer.writeInt32(-1739392570);
            nativeByteBuffer.writeString(str3);
            String str4 = this.Q;
            if (str4 == null) {
                nativeByteBuffer.writeInt32(1450380236);
            } else {
                nativeByteBuffer.writeInt32(-1222740358);
                nativeByteBuffer.writeString(str4);
            }
            String str5 = this.R;
            if (str5 == null) {
                nativeByteBuffer.writeInt32(1450380236);
            } else {
                nativeByteBuffer.writeInt32(-1222740358);
                nativeByteBuffer.writeString(str5);
            }
            nativeByteBuffer.writeInt64(this.S);
            nativeByteBuffer.writeInt64(this.T);
            nativeByteBuffer.writeFloat(this.U);
            nativeByteBuffer.writeFloat(this.V);
            nativeByteBuffer.writeFloat(this.W);
        }
        TLRPC.InputPeer inputPeer = this.f0;
        if (inputPeer != null) {
            inputPeer.serializeToStream(nativeByteBuffer);
        } else {
            new TLRPC.TL_inputPeerSelf().serializeToStream(nativeByteBuffer);
        }
        String str6 = this.X;
        if (TextUtils.isEmpty(str6)) {
            nativeByteBuffer.writeInt32(1450380236);
        } else {
            nativeByteBuffer.writeInt32(884090137);
            nativeByteBuffer.writeString(str6);
            nativeByteBuffer.writeInt64(this.Z);
            nativeByteBuffer.writeInt64(this.a0);
            nativeByteBuffer.writeFloat(this.b0);
            nativeByteBuffer.writeFloat(this.c0);
            nativeByteBuffer.writeFloat(this.d0);
        }
        nativeByteBuffer.writeFloat(this.e0);
        nativeByteBuffer.writeInt64(this.g0);
        String str7 = this.h0;
        if (str7 != null) {
            str = str7;
        }
        nativeByteBuffer.writeString(str);
        TLRPC.InputMedia inputMedia = this.i0;
        if (inputMedia == null) {
            nativeByteBuffer.writeInt32(1450380236);
        } else {
            inputMedia.serializeToStream(nativeByteBuffer);
        }
        rp2 rp2Var = this.j0;
        if (rp2Var != null && rp2Var.e.size() > 1 && (arrayList = this.k0) != null && arrayList.size() > 1) {
            nativeByteBuffer.writeInt32(-559038737);
            nativeByteBuffer.writeString(rp2Var.a);
            int size5 = arrayList.size();
            while (i < size5) {
                Object obj = arrayList.get(i);
                i++;
                ((m0d) obj).serializeToStream(nativeByteBuffer);
            }
        } else {
            nativeByteBuffer.writeInt32(1450380236);
        }
        s17 s17Var = this.o;
        if (s17Var == null) {
            nativeByteBuffer.writeInt32(1450380236);
        } else {
            s17Var.serializeToStream(nativeByteBuffer);
        }
        TLRPC.InputDocument inputDocument = this.P;
        if (inputDocument == null) {
            nativeByteBuffer.writeInt32(1450380236);
        } else {
            inputDocument.serializeToStream(nativeByteBuffer);
        }
    }

    public wx3(bsb bsbVar) {
        float[] fArr = new float[9];
        this.s = fArr;
        ArrayList arrayList = new ArrayList();
        this.x = arrayList;
        this.V = 1.0f;
        this.W = 1.0f;
        this.d0 = 1.0f;
        this.e0 = 1.0f;
        this.a = bsbVar.b;
        this.b = bsbVar.d;
        File file = bsbVar.O0;
        this.c = file == null ? "" : file.toString();
        File file2 = bsbVar.N0;
        this.d = file2 == null ? "" : file2.toString();
        this.e = bsbVar.K;
        File file3 = bsbVar.L;
        this.f = file3 == null ? "" : file3.toString();
        this.g = bsbVar.M;
        this.h = bsbVar.Y;
        float f = bsbVar.Z;
        long j = bsbVar.h0;
        float f2 = (float) j;
        this.i = f * f2;
        this.j = bsbVar.a0 * f2;
        this.k = bsbVar.Q;
        this.l = bsbVar.R;
        this.m = bsbVar.k0;
        this.n = bsbVar.l0;
        this.o = bsbVar.m0;
        this.p = bsbVar.i0;
        this.q = bsbVar.j0;
        this.r = j;
        bsbVar.n0.getValues(fArr);
        this.t = bsbVar.A0;
        this.u = bsbVar.B0;
        CharSequence[] charSequenceArr = {bsbVar.C0};
        this.w = bsbVar.D0 ? x57.e0(bsbVar.a).Z(charSequenceArr, true, true) : null;
        CharSequence charSequence = charSequenceArr[0];
        this.v = charSequence == null ? "" : charSequence.toString();
        arrayList.addAll(bsbVar.F0);
        File file4 = bsbVar.P0;
        this.y = file4 == null ? "" : file4.toString();
        File file5 = bsbVar.R0;
        this.z = file5 == null ? "" : file5.toString();
        this.A = bsbVar.S0;
        this.B = bsbVar.T0;
        this.C = bsbVar.U0;
        File file6 = bsbVar.Z0;
        this.D = file6 != null ? file6.toString() : "";
        this.E = bsbVar.a1;
        this.F = bsbVar.I0;
        this.M = bsbVar.w;
        this.N = bsbVar.x;
        this.O = bsbVar.y;
        this.P = bsbVar.z;
        this.Q = bsbVar.A;
        this.R = bsbVar.B;
        this.S = bsbVar.C;
        this.T = bsbVar.D;
        this.U = bsbVar.E;
        this.V = bsbVar.F;
        this.W = bsbVar.G;
        File file7 = bsbVar.o0;
        this.X = file7 != null ? file7.getAbsolutePath() : null;
        this.Y = bsbVar.p0;
        this.Z = bsbVar.q0;
        this.a0 = bsbVar.r0;
        this.b0 = bsbVar.s0;
        this.c0 = bsbVar.t0;
        this.d0 = bsbVar.u0;
        this.e0 = bsbVar.P;
        this.f0 = bsbVar.v0;
        this.g0 = bsbVar.J0;
        this.h0 = bsbVar.K0;
        this.i0 = bsbVar.L0;
        this.j0 = bsbVar.S;
        this.k0 = m0d.a(bsbVar);
    }
}
