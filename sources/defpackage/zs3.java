package defpackage;

import android.graphics.PointF;
import android.text.SpannableString;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
public final class zs3 {
    public final long A;
    public final ArrayList B;
    public final ArrayList C;
    public final String D;
    public final fs6 E;
    public final int F;
    public boolean G;
    public int H;
    public long I;
    public long J;
    public long K;
    public long L;
    public final boolean M;
    public final jxb N;
    public final String O;
    public final c1c P;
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
    public final h4c f0;
    public final boolean g;
    public final long g0;
    public final boolean h;
    public final String h0;
    public final long i;
    public final v2c i0;
    public final long j;
    public final il2 j0;
    public final int k;
    public final ArrayList k0;
    public final int l;
    public final int m;
    public final int n;
    public final wr6 o;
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

    public zs3(NativeByteBuffer nativeByteBuffer) {
        int readInt32;
        TLObject c5cVar;
        this.s = new float[9];
        this.x = new ArrayList();
        this.V = 1.0f;
        this.W = 1.0f;
        this.d0 = 1.0f;
        this.e0 = 1.0f;
        TLObject tLObject = null;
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
                    this.w.add(fec.TLdeserialize(nativeByteBuffer, nativeByteBuffer.readInt32(true), true));
                }
                if (nativeByteBuffer.readInt32(true) == 481674261) {
                    int readInt323 = nativeByteBuffer.readInt32(true);
                    this.x.clear();
                    for (int i3 = 0; i3 < readInt323; i3++) {
                        ArrayList arrayList = this.x;
                        int readInt324 = nativeByteBuffer.readInt32(true);
                        int i4 = z4c.a;
                        switch (readInt324) {
                            case -2079962673:
                                c5cVar = new c5c();
                                break;
                            case -1877932953:
                                c5cVar = new h5c();
                                break;
                            case -991594219:
                                c5cVar = new b5c((byte) 3);
                                break;
                            case -697604407:
                                c5cVar = new b5c((byte) 2);
                                break;
                            case -380694650:
                                c5cVar = new g5c();
                                break;
                            case 195371015:
                                c5cVar = new b5c((byte) 4);
                                break;
                            case 218751099:
                                c5cVar = new TLObject();
                                break;
                            case 320652927:
                                c5cVar = new f5c();
                                break;
                            case 407582158:
                                c5cVar = new TLObject();
                                break;
                            case 793067081:
                                c5cVar = new TLObject();
                                break;
                            case 1515179237:
                                c5cVar = new b5c((byte) 0);
                                break;
                            case 2009975281:
                                c5cVar = new b5c((byte) 1);
                                break;
                            default:
                                c5cVar = null;
                                break;
                        }
                        arrayList.add((z4c) TLObject.TLdeserialize("InputPrivacyRule", c5cVar, (InputSerializedData) nativeByteBuffer, readInt324, true));
                    }
                    nativeByteBuffer.readBool(true);
                    String readString4 = nativeByteBuffer.readString(true);
                    this.y = readString4;
                    if (readString4 != null && readString4.length() == 0) {
                        this.y = null;
                    }
                    this.A = nativeByteBuffer.readInt64(true);
                    if (nativeByteBuffer.readInt32(true) == 481674261) {
                        int readInt325 = nativeByteBuffer.readInt32(true);
                        for (int i5 = 0; i5 < readInt325; i5++) {
                            if (this.B == null) {
                                this.B = new ArrayList();
                            }
                            this.B.add(new zlf(nativeByteBuffer, true, true));
                        }
                        if (nativeByteBuffer.readInt32(true) == 481674261) {
                            int readInt326 = nativeByteBuffer.readInt32(true);
                            for (int i6 = 0; i6 < readInt326; i6++) {
                                if (this.C == null) {
                                    this.C = new ArrayList();
                                }
                                this.C.add(c1c.a(nativeByteBuffer, nativeByteBuffer.readInt32(true), true));
                            }
                            String readString5 = nativeByteBuffer.readString(true);
                            this.D = readString5;
                            if (readString5 != null && readString5.length() == 0) {
                                this.D = null;
                            }
                            int readInt327 = nativeByteBuffer.readInt32(true);
                            if (readInt327 == 1450380236) {
                                this.E = null;
                            } else if (readInt327 == -1318387530) {
                                fs6 fs6Var = new fs6();
                                this.E = fs6Var;
                                fs6Var.a = nativeByteBuffer.readFloat(true);
                                fs6Var.b = nativeByteBuffer.readFloat(true);
                                fs6Var.c = nativeByteBuffer.readFloat(true);
                                fs6Var.d = nativeByteBuffer.readFloat(true);
                                fs6Var.e = nativeByteBuffer.readFloat(true);
                                fs6Var.f = nativeByteBuffer.readFloat(true);
                                fs6Var.g = nativeByteBuffer.readFloat(true);
                                fs6Var.h = nativeByteBuffer.readInt32(true);
                                fs6Var.i = nativeByteBuffer.readInt32(true);
                                fs6Var.j = nativeByteBuffer.readFloat(true);
                                fs6Var.k = nativeByteBuffer.readFloat(true);
                                fs6Var.l = nativeByteBuffer.readFloat(true);
                                fs6Var.m = nativeByteBuffer.readFloat(true);
                                fs6Var.n = nativeByteBuffer.readInt32(true);
                                fs6Var.o = nativeByteBuffer.readFloat(true);
                                dx4 dx4Var = fs6Var.p;
                                ((de8) dx4Var.b).c(nativeByteBuffer);
                                ((de8) dx4Var.c).c(nativeByteBuffer);
                                ((de8) dx4Var.d).c(nativeByteBuffer);
                                ((de8) dx4Var.e).c(nativeByteBuffer);
                                fs6Var.q = nativeByteBuffer.readFloat(true);
                                if (nativeByteBuffer.readInt32(true) == 1450380236) {
                                    fs6Var.r = null;
                                } else {
                                    PointF pointF = fs6Var.r;
                                    if (pointF == null) {
                                        pointF = new PointF();
                                        fs6Var.r = pointF;
                                    }
                                    pointF.x = nativeByteBuffer.readFloat(true);
                                    fs6Var.r.y = nativeByteBuffer.readFloat(true);
                                }
                                fs6Var.s = nativeByteBuffer.readFloat(true);
                                fs6Var.t = nativeByteBuffer.readFloat(true);
                            }
                            if (nativeByteBuffer.remaining() >= 4) {
                                this.F = nativeByteBuffer.readInt32(true);
                            }
                            if (nativeByteBuffer.remaining() > 0) {
                                if (nativeByteBuffer.readInt32(true) == 481674261) {
                                    nativeByteBuffer.readInt32(true);
                                } else {
                                    tk4.h("Vector magic in StoryDraft parse error (5)");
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
                                int readInt328 = nativeByteBuffer.readInt32(true);
                                if (readInt328 == 1450380236) {
                                    this.N = null;
                                } else {
                                    if (-994444869 != readInt328) {
                                        int i7 = jxb.a;
                                    } else {
                                        tLObject = new TLObject();
                                    }
                                    this.N = (jxb) TLObject.TLdeserialize("error", tLObject, (InputSerializedData) nativeByteBuffer, readInt328, true);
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
                                this.f0 = h4c.a(nativeByteBuffer, nativeByteBuffer.readInt32(true), true);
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
                                int readInt329 = nativeByteBuffer.readInt32(true);
                                if (readInt329 != 1450380236) {
                                    this.i0 = v2c.a(nativeByteBuffer, readInt329, true);
                                }
                            }
                            if (nativeByteBuffer.remaining() > 0 && nativeByteBuffer.readInt32(true) == -559038737) {
                                this.j0 = new il2(nativeByteBuffer.readString(true));
                                this.k0 = new ArrayList();
                                for (int i8 = 0; i8 < this.j0.e.size(); i8++) {
                                    amf amfVar = new amf();
                                    amfVar.readParams(nativeByteBuffer, true);
                                    amfVar.r = (hl2) this.j0.e.get(i8);
                                    this.k0.add(amfVar);
                                }
                            }
                            if (nativeByteBuffer.remaining() > 0 && nativeByteBuffer.readInt32(true) == 1151577037) {
                                wr6 wr6Var = new wr6();
                                this.o = wr6Var;
                                wr6Var.readParams(nativeByteBuffer, true);
                            }
                            if (nativeByteBuffer.remaining() > 0 && (readInt32 = nativeByteBuffer.readInt32(true)) == 448771445) {
                                this.P = c1c.a(nativeByteBuffer, readInt32, true);
                                return;
                            }
                            return;
                        }
                        tk4.h("Vector magic in StoryDraft parse error (4)");
                        throw null;
                    }
                    tk4.h("Vector magic in StoryDraft parse error (3)");
                    throw null;
                }
                tk4.h("Vector magic in StoryDraft parse error (2)");
                throw null;
            }
            tk4.h("Vector magic in StoryDraft parse error (1)");
            throw null;
        }
        tk4.h("StoryDraft parse error");
        throw null;
    }

    public final bbb a() {
        bbb bbbVar = new bbb();
        bbbVar.b = this.a;
        bbbVar.c = true;
        bbbVar.d = this.b;
        String str = this.c;
        if (!TextUtils.isEmpty(str)) {
            bbbVar.O0 = new File(str);
        }
        String str2 = this.d;
        if (!TextUtils.isEmpty(str2)) {
            bbbVar.N0 = new File(str2);
        }
        bbbVar.K = this.e;
        String str3 = this.f;
        if (str3 != null) {
            bbbVar.L = new File(str3);
        }
        bbbVar.M = this.g;
        bbbVar.Y = this.h;
        long j = this.r;
        bbbVar.h0 = j;
        if (j > 0) {
            float f = (float) j;
            bbbVar.Z = ((float) this.i) / f;
            bbbVar.a0 = ((float) this.j) / f;
        } else {
            bbbVar.Z = 0.0f;
            bbbVar.a0 = 1.0f;
        }
        bbbVar.Q = this.k;
        bbbVar.R = this.l;
        bbbVar.k0 = this.m;
        bbbVar.l0 = this.n;
        bbbVar.m0 = this.o;
        bbbVar.i0 = this.p;
        bbbVar.j0 = this.q;
        bbbVar.n0.setValues(this.s);
        bbbVar.A0 = this.t;
        bbbVar.B0 = this.u;
        ArrayList arrayList = null;
        String str4 = this.v;
        int i = 0;
        if (str4 != null) {
            SpannableString spannableString = new SpannableString(str4);
            if (ave.i2 == null) {
                ave.N();
            }
            CharSequence m = wx3.m(spannableString, ave.i2.getFontMetricsInt(), true, null, 0);
            z77.b(m, this.w, true, false, true, false, 0);
            bbbVar.C0 = z77.Q5(m, this.w, ave.i2.getFontMetricsInt(), false);
        } else {
            bbbVar.C0 = "";
        }
        ArrayList arrayList2 = bbbVar.F0;
        arrayList2.clear();
        arrayList2.addAll(this.x);
        String str5 = this.y;
        if (str5 != null) {
            bbbVar.P0 = new File(str5);
        }
        String str6 = this.z;
        if (str6 != null) {
            bbbVar.R0 = new File(str6);
        }
        bbbVar.S0 = this.A;
        bbbVar.T0 = this.B;
        bbbVar.U0 = this.C;
        String str7 = this.D;
        if (str7 != null) {
            bbbVar.Z0 = new File(str7);
        }
        bbbVar.a1 = this.E;
        bbbVar.I0 = this.F;
        bbbVar.g = this.G;
        bbbVar.f = this.H;
        bbbVar.e = this.I;
        bbbVar.J = this.L;
        bbbVar.I = this.K;
        bbbVar.H = this.J;
        bbbVar.w = this.M;
        bbbVar.x = this.N;
        bbbVar.y = this.O;
        bbbVar.z = this.P;
        bbbVar.A = this.Q;
        bbbVar.B = this.R;
        bbbVar.C = this.S;
        bbbVar.D = this.T;
        bbbVar.E = this.U;
        bbbVar.F = this.V;
        bbbVar.G = this.W;
        String str8 = this.X;
        if (str8 != null) {
            bbbVar.o0 = new File(str8);
        }
        bbbVar.p0 = this.Y;
        bbbVar.q0 = this.Z;
        bbbVar.r0 = this.a0;
        bbbVar.s0 = this.b0;
        bbbVar.t0 = this.c0;
        bbbVar.u0 = this.d0;
        bbbVar.P = this.e0;
        bbbVar.v0 = this.f0;
        bbbVar.J0 = this.g0;
        bbbVar.K0 = this.h0;
        bbbVar.L0 = this.i0;
        bbbVar.S = this.j0;
        int i2 = amf.C;
        ArrayList arrayList3 = this.k0;
        if (arrayList3 != null) {
            arrayList = new ArrayList();
            int size = arrayList3.size();
            while (i < size) {
                Object obj = arrayList3.get(i);
                i++;
                amf amfVar = (amf) obj;
                bbb bbbVar2 = new bbb();
                bbbVar2.K = amfVar.b;
                bbbVar2.Y = amfVar.c;
                bbbVar2.L = new File(amfVar.d);
                bbbVar2.P = amfVar.e;
                bbbVar2.U = amfVar.i;
                bbbVar2.X = amfVar.f;
                bbbVar2.V = amfVar.j;
                bbbVar2.W = amfVar.k;
                bbbVar2.k0 = amfVar.l;
                bbbVar2.l0 = amfVar.m;
                bbbVar2.h0 = amfVar.o;
                arrayList.add(bbbVar2);
            }
        }
        bbbVar.T = arrayList;
        return bbbVar;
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
                ((fec) arrayList2.get(i3)).serializeToStream(nativeByteBuffer);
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
                ((z4c) arrayList3.get(i4)).serializeToStream(nativeByteBuffer);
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
                ((zlf) arrayList4.get(i5)).b(nativeByteBuffer, true);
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
                ((c1c) arrayList5.get(i6)).serializeToStream(nativeByteBuffer);
            }
        }
        String str = "";
        String str2 = this.D;
        if (str2 == null) {
            str2 = "";
        }
        nativeByteBuffer.writeString(str2);
        fs6 fs6Var = this.E;
        if (fs6Var == null) {
            nativeByteBuffer.writeInt32(1450380236);
        } else {
            nativeByteBuffer.writeInt32(-1318387530);
            nativeByteBuffer.writeFloat(fs6Var.a);
            nativeByteBuffer.writeFloat(fs6Var.b);
            nativeByteBuffer.writeFloat(fs6Var.c);
            nativeByteBuffer.writeFloat(fs6Var.d);
            nativeByteBuffer.writeFloat(fs6Var.e);
            nativeByteBuffer.writeFloat(fs6Var.f);
            nativeByteBuffer.writeFloat(fs6Var.g);
            nativeByteBuffer.writeInt32(fs6Var.h);
            nativeByteBuffer.writeInt32(fs6Var.i);
            nativeByteBuffer.writeFloat(fs6Var.j);
            nativeByteBuffer.writeFloat(fs6Var.k);
            nativeByteBuffer.writeFloat(fs6Var.l);
            nativeByteBuffer.writeFloat(fs6Var.m);
            nativeByteBuffer.writeInt32(fs6Var.n);
            nativeByteBuffer.writeFloat(fs6Var.o);
            dx4 dx4Var = fs6Var.p;
            ((de8) dx4Var.b).d(nativeByteBuffer);
            ((de8) dx4Var.c).d(nativeByteBuffer);
            ((de8) dx4Var.d).d(nativeByteBuffer);
            ((de8) dx4Var.e).d(nativeByteBuffer);
            nativeByteBuffer.writeFloat(fs6Var.q);
            if (fs6Var.r == null) {
                nativeByteBuffer.writeInt32(1450380236);
            } else {
                nativeByteBuffer.writeInt32(-559038737);
                nativeByteBuffer.writeFloat(fs6Var.r.x);
                nativeByteBuffer.writeFloat(fs6Var.r.y);
            }
            nativeByteBuffer.writeFloat(fs6Var.s);
            nativeByteBuffer.writeFloat(fs6Var.t);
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
        jxb jxbVar = this.N;
        if (jxbVar == null) {
            nativeByteBuffer.writeInt32(1450380236);
        } else {
            jxbVar.serializeToStream(nativeByteBuffer);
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
        h4c h4cVar = this.f0;
        if (h4cVar != null) {
            h4cVar.serializeToStream(nativeByteBuffer);
        } else {
            new TLObject();
            nativeByteBuffer.writeInt32(2107670217);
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
        v2c v2cVar = this.i0;
        if (v2cVar == null) {
            nativeByteBuffer.writeInt32(1450380236);
        } else {
            v2cVar.serializeToStream(nativeByteBuffer);
        }
        il2 il2Var = this.j0;
        if (il2Var != null && il2Var.e.size() > 1 && (arrayList = this.k0) != null && arrayList.size() > 1) {
            nativeByteBuffer.writeInt32(-559038737);
            nativeByteBuffer.writeString(il2Var.a);
            int size5 = arrayList.size();
            while (i < size5) {
                Object obj = arrayList.get(i);
                i++;
                ((amf) obj).serializeToStream(nativeByteBuffer);
            }
        } else {
            nativeByteBuffer.writeInt32(1450380236);
        }
        wr6 wr6Var = this.o;
        if (wr6Var == null) {
            nativeByteBuffer.writeInt32(1450380236);
        } else {
            wr6Var.serializeToStream(nativeByteBuffer);
        }
        c1c c1cVar = this.P;
        if (c1cVar == null) {
            nativeByteBuffer.writeInt32(1450380236);
        } else {
            c1cVar.serializeToStream(nativeByteBuffer);
        }
    }

    public zs3(bbb bbbVar) {
        float[] fArr = new float[9];
        this.s = fArr;
        ArrayList arrayList = new ArrayList();
        this.x = arrayList;
        this.V = 1.0f;
        this.W = 1.0f;
        this.d0 = 1.0f;
        this.e0 = 1.0f;
        this.a = bbbVar.b;
        this.b = bbbVar.d;
        File file = bbbVar.O0;
        this.c = file == null ? "" : file.toString();
        File file2 = bbbVar.N0;
        this.d = file2 == null ? "" : file2.toString();
        this.e = bbbVar.K;
        File file3 = bbbVar.L;
        this.f = file3 == null ? "" : file3.toString();
        this.g = bbbVar.M;
        this.h = bbbVar.Y;
        float f = bbbVar.Z;
        long j = bbbVar.h0;
        float f2 = (float) j;
        this.i = f * f2;
        this.j = bbbVar.a0 * f2;
        this.k = bbbVar.Q;
        this.l = bbbVar.R;
        this.m = bbbVar.k0;
        this.n = bbbVar.l0;
        this.o = bbbVar.m0;
        this.p = bbbVar.i0;
        this.q = bbbVar.j0;
        this.r = j;
        bbbVar.n0.getValues(fArr);
        this.t = bbbVar.A0;
        this.u = bbbVar.B0;
        CharSequence[] charSequenceArr = {bbbVar.C0};
        this.w = bbbVar.D0 ? cw6.e0(bbbVar.a).Z(charSequenceArr, true, true) : null;
        CharSequence charSequence = charSequenceArr[0];
        this.v = charSequence == null ? "" : charSequence.toString();
        arrayList.addAll(bbbVar.F0);
        File file4 = bbbVar.P0;
        this.y = file4 == null ? "" : file4.toString();
        File file5 = bbbVar.R0;
        this.z = file5 == null ? "" : file5.toString();
        this.A = bbbVar.S0;
        this.B = bbbVar.T0;
        this.C = bbbVar.U0;
        File file6 = bbbVar.Z0;
        this.D = file6 != null ? file6.toString() : "";
        this.E = bbbVar.a1;
        this.F = bbbVar.I0;
        this.M = bbbVar.w;
        this.N = bbbVar.x;
        this.O = bbbVar.y;
        this.P = bbbVar.z;
        this.Q = bbbVar.A;
        this.R = bbbVar.B;
        this.S = bbbVar.C;
        this.T = bbbVar.D;
        this.U = bbbVar.E;
        this.V = bbbVar.F;
        this.W = bbbVar.G;
        File file7 = bbbVar.o0;
        this.X = file7 != null ? file7.getAbsolutePath() : null;
        this.Y = bbbVar.p0;
        this.Z = bbbVar.q0;
        this.a0 = bbbVar.r0;
        this.b0 = bbbVar.s0;
        this.c0 = bbbVar.t0;
        this.d0 = bbbVar.u0;
        this.e0 = bbbVar.P;
        this.f0 = bbbVar.v0;
        this.g0 = bbbVar.J0;
        this.h0 = bbbVar.K0;
        this.i0 = bbbVar.L0;
        this.j0 = bbbVar.S;
        this.k0 = amf.a(bbbVar);
    }
}
