package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
public final class wd0 extends z1 {
    public static final yl4 E;
    public static final yl4 b;
    public static final yl4 c;
    public static final yl4 d;
    public static final yl4 e;
    public static final yl4 f;
    public static final yl4 h;
    public static final yl4 n;
    public static final yl4 r;
    public static final yl4 s;
    public static final yl4 w;
    public static final yl4 x;
    public static final yl4 y;
    public xd0 a;

    static {
        sb4 sb4Var = new sb4(wd0.class, "AvcConfigurationBox.java");
        sb4Var.e(sb4Var.d("getConfigurationVersion", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        sb4Var.e(sb4Var.d("getAvcProfileIndication", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        e = sb4Var.e(sb4Var.d("setAvcLevelIndication", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "avcLevelIndication", "void"));
        f = sb4Var.e(sb4Var.d("setLengthSizeMinusOne", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "lengthSizeMinusOne", "void"));
        h = sb4Var.e(sb4Var.d("setSequenceParameterSets", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "java.util.List", "sequenceParameterSets", "void"));
        n = sb4Var.e(sb4Var.d("setPictureParameterSets", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "java.util.List", "pictureParameterSets", "void"));
        sb4Var.e(sb4Var.d("getChromaFormat", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        r = sb4Var.e(sb4Var.d("setChromaFormat", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "chromaFormat", "void"));
        sb4Var.e(sb4Var.d("getBitDepthLumaMinus8", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        s = sb4Var.e(sb4Var.d("setBitDepthLumaMinus8", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "bitDepthLumaMinus8", "void"));
        sb4Var.e(sb4Var.d("getBitDepthChromaMinus8", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        w = sb4Var.e(sb4Var.d("setBitDepthChromaMinus8", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "bitDepthChromaMinus8", "void"));
        sb4Var.e(sb4Var.d("getProfileCompatibility", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        sb4Var.e(sb4Var.d("getSequenceParameterSetExts", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "java.util.List"));
        sb4Var.e(sb4Var.d("setSequenceParameterSetExts", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "java.util.List", "sequenceParameterSetExts", "void"));
        sb4Var.e(sb4Var.d("hasExts", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "boolean"));
        sb4Var.e(sb4Var.d("setHasExts", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "boolean", "hasExts", "void"));
        x = sb4Var.e(sb4Var.d("getContentSize", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "long"));
        y = sb4Var.e(sb4Var.d("getContent", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "java.nio.ByteBuffer", "byteBuffer", "void"));
        sb4Var.e(sb4Var.d("getSPS", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "[Ljava.lang.String;"));
        sb4Var.e(sb4Var.d("getPPS", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "[Ljava.lang.String;"));
        sb4Var.e(sb4Var.d("getavcDecoderConfigurationRecord", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "com.mp4parser.iso14496.part15.AvcDecoderConfigurationRecord"));
        E = sb4Var.e(sb4Var.d("toString", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "java.lang.String"));
        sb4Var.e(sb4Var.d("getAvcLevelIndication", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        sb4Var.e(sb4Var.d("getLengthSizeMinusOne", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        sb4Var.e(sb4Var.d("getSequenceParameterSets", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "java.util.List"));
        sb4Var.e(sb4Var.d("getPictureParameterSets", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "java.util.List"));
        b = sb4Var.e(sb4Var.d("setConfigurationVersion", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "configurationVersion", "void"));
        c = sb4Var.e(sb4Var.d("setAvcProfileIndication", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "avcProfileIndication", "void"));
        d = sb4Var.e(sb4Var.d("setProfileCompatibility", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "profileCompatibility", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        int i;
        ?? obj = new Object();
        obj.f = new ArrayList();
        obj.g = new ArrayList();
        obj.h = true;
        obj.i = 1;
        obj.j = 0;
        obj.k = 0;
        obj.l = new ArrayList();
        obj.m = 63;
        obj.n = 7;
        obj.o = 31;
        obj.p = 31;
        obj.q = 31;
        obj.a = k1f.i(byteBuffer);
        obj.b = k1f.a(byteBuffer.get());
        obj.c = k1f.a(byteBuffer.get());
        obj.d = k1f.a(byteBuffer.get());
        tz7 tz7Var = new tz7(byteBuffer, (byte) 1);
        obj.m = tz7Var.a(6);
        obj.e = tz7Var.a(2);
        obj.n = tz7Var.a(3);
        int a = tz7Var.a(5);
        for (int i2 = 0; i2 < a; i2++) {
            byte[] bArr = new byte[k1f.f(byteBuffer)];
            byteBuffer.get(bArr);
            obj.f.add(bArr);
        }
        long a2 = k1f.a(byteBuffer.get());
        for (int i3 = 0; i3 < a2; i3++) {
            byte[] bArr2 = new byte[k1f.f(byteBuffer)];
            byteBuffer.get(bArr2);
            obj.g.add(bArr2);
        }
        if (byteBuffer.remaining() < 4) {
            obj.h = false;
        }
        if (obj.h && ((i = obj.b) == 100 || i == 110 || i == 122 || i == 144)) {
            tz7 tz7Var2 = new tz7(byteBuffer, (byte) 1);
            obj.o = tz7Var2.a(6);
            obj.i = tz7Var2.a(2);
            obj.p = tz7Var2.a(5);
            obj.j = tz7Var2.a(3);
            obj.q = tz7Var2.a(5);
            obj.k = tz7Var2.a(3);
            long a3 = k1f.a(byteBuffer.get());
            for (int i4 = 0; i4 < a3; i4++) {
                byte[] bArr3 = new byte[k1f.f(byteBuffer)];
                byteBuffer.get(bArr3);
                obj.l.add(bArr3);
            }
        } else {
            obj.i = -1;
            obj.j = -1;
            obj.k = -1;
        }
        this.a = obj;
    }

    public final void d(int i) {
        ds1.s(sb4.c(e, this, this, new Integer(i)));
        this.a.d = i;
    }

    public final void e(int i) {
        ds1.s(sb4.c(c, this, this, new Integer(i)));
        this.a.b = i;
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        ds1.s(sb4.c(y, this, this, byteBuffer));
        xd0 xd0Var = this.a;
        l1f.f(xd0Var.a, byteBuffer);
        byteBuffer.put((byte) (xd0Var.b & 255));
        byteBuffer.put((byte) (xd0Var.c & 255));
        byteBuffer.put((byte) (xd0Var.d & 255));
        tz7 tz7Var = new tz7(byteBuffer, (byte) 2);
        tz7Var.c(xd0Var.m, 6);
        tz7Var.c(xd0Var.e, 2);
        tz7Var.c(xd0Var.n, 3);
        tz7Var.c(xd0Var.g.size(), 5);
        ArrayList arrayList = xd0Var.f;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            byte[] bArr = (byte[]) obj;
            l1f.d(bArr.length, byteBuffer);
            byteBuffer.put(bArr);
        }
        byteBuffer.put((byte) (xd0Var.g.size() & 255));
        ArrayList arrayList2 = xd0Var.g;
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            byte[] bArr2 = (byte[]) obj2;
            l1f.d(bArr2.length, byteBuffer);
            byteBuffer.put(bArr2);
        }
        if (xd0Var.h) {
            int i4 = xd0Var.b;
            if (i4 == 100 || i4 == 110 || i4 == 122 || i4 == 144) {
                tz7 tz7Var2 = new tz7(byteBuffer, (byte) 2);
                tz7Var2.c(xd0Var.o, 6);
                tz7Var2.c(xd0Var.i, 2);
                tz7Var2.c(xd0Var.p, 5);
                tz7Var2.c(xd0Var.j, 3);
                tz7Var2.c(xd0Var.q, 5);
                tz7Var2.c(xd0Var.k, 3);
                ArrayList arrayList3 = xd0Var.l;
                int size3 = arrayList3.size();
                while (i < size3) {
                    Object obj3 = arrayList3.get(i);
                    i++;
                    byte[] bArr3 = (byte[]) obj3;
                    l1f.d(bArr3.length, byteBuffer);
                    byteBuffer.put(bArr3);
                }
            }
        }
    }

    @Override
    public final long getContentSize() {
        int i;
        ds1.s(sb4.b(x, this, this));
        xd0 xd0Var = this.a;
        ArrayList arrayList = xd0Var.f;
        int size = arrayList.size();
        long j = 6;
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            j = j + 2 + ((byte[]) obj).length;
        }
        long j2 = j + 1;
        ArrayList arrayList2 = xd0Var.g;
        int size2 = arrayList2.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList2.get(i4);
            i4++;
            j2 = j2 + 2 + ((byte[]) obj2).length;
        }
        if (xd0Var.h && ((i = xd0Var.b) == 100 || i == 110 || i == 122 || i == 144)) {
            long j3 = j2 + 4;
            ArrayList arrayList3 = xd0Var.l;
            int size3 = arrayList3.size();
            while (i2 < size3) {
                Object obj3 = arrayList3.get(i2);
                i2++;
                j3 = j3 + 2 + ((byte[]) obj3).length;
            }
            return j3;
        }
        return j2;
    }

    public final String toString() {
        cia b2 = sb4.b(E, this, this);
        el9.a().getClass();
        el9.b(b2);
        return "AvcConfigurationBox{avcDecoderConfigurationRecord=" + this.a + '}';
    }
}
