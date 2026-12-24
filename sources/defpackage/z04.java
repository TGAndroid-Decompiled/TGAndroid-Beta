package defpackage;

import android.content.SharedPreferences;
import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
import org.telegram.messenger.video.MediaCodecVideoConvertor;
public final class z04 implements Runnable {
    public final byte a;
    public Object b;

    public z04() {
        this.a = (byte) 26;
    }

    private final void a() {
        boolean z;
        File file;
        int i;
        String str;
        int i2;
        String str2;
        int i3;
        int i4;
        long j;
        boolean z2;
        boolean z3;
        MediaController x = MediaController.x();
        f27 f27Var = (f27) this.b;
        fi7 fi7Var = f27Var.a;
        n0d n0dVar = f27Var.b;
        if (fi7Var != null && n0dVar != null) {
            String str3 = n0dVar.o;
            long j2 = n0dVar.p;
            long j3 = n0dVar.a;
            long j4 = n0dVar.c;
            long j5 = n0dVar.b;
            int i5 = n0dVar.k;
            int i6 = n0dVar.l;
            int i7 = n0dVar.g;
            int i8 = n0dVar.h;
            int i9 = n0dVar.i;
            int i10 = n0dVar.n;
            int i11 = n0dVar.m;
            int i12 = n0dVar.j;
            if (!km3.B(fi7.E0(fi7Var.k)) && !n0dVar.V) {
                z = false;
            } else {
                z = true;
            }
            File file2 = new File(fi7Var.k.attachPath);
            if (file2.exists()) {
                file2.delete();
            }
            if (g41.a) {
                file = file2;
                StringBuilder sb = new StringBuilder("begin convert ");
                sb.append(str3);
                sb.append(" startTime = ");
                sb.append(j3);
                sb.append(" avatarStartTime = ");
                sb.append(j4);
                sb.append(" endTime ");
                sb.append(j5);
                sb.append(" rWidth = ");
                sb.append(i5);
                sb.append(" rHeight = ");
                sb.append(i6);
                sb.append(" rotation = ");
                sb.append(i7);
                sb.append(" oWidth = ");
                sb.append(i8);
                sb.append(" oHeight = ");
                sb.append(i9);
                sb.append(" framerate = ");
                sb.append(i10);
                sb.append(" bitrate = ");
                i = i11;
                sb.append(i);
                str = str3;
                sb.append(" originalBitrate = ");
                i2 = i12;
                sb.append(i2);
                tk4.b(sb.toString());
            } else {
                file = file2;
                i = i11;
                str = str3;
                i2 = i12;
            }
            if (str == null) {
                str2 = "";
            } else {
                str2 = str;
            }
            int i13 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
            if (i13 > 0 && j5 > 0) {
                j = j5 - j3;
                i3 = i2;
                i4 = i;
            } else {
                i3 = i2;
                if (j5 > 0) {
                    i4 = i;
                    j = j5;
                } else {
                    i4 = i;
                    long j6 = n0dVar.w;
                    if (i13 > 0) {
                        j6 -= j3;
                    }
                    j = j6;
                }
            }
            if (i10 == 0) {
                i10 = 25;
            } else if (i10 > 59) {
                i10 = 59;
            }
            if (i7 == 90 || i7 == 270) {
                i6 = i5;
                i5 = i6;
            }
            if (!n0dVar.Z && i10 > 40 && Math.min(i6, i5) <= 480) {
                i10 = 30;
            }
            if (j4 == -1 && n0dVar.I == null && n0dVar.H == null && n0dVar.C == null && n0dVar.B == null && i5 == i8 && i6 == i9 && i7 == 0 && !n0dVar.s && j3 == -1 && n0dVar.b0.isEmpty()) {
                z2 = false;
            } else {
                z2 = true;
            }
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("videoconvert", 0);
            long currentTimeMillis = System.currentTimeMillis();
            File file3 = file;
            u90 u90Var = new u90(x, n0dVar, file3, f27Var);
            n0dVar.X = true;
            MediaCodecVideoConvertor mediaCodecVideoConvertor = new MediaCodecVideoConvertor();
            MediaCodecVideoConvertor.ConvertVideoParams of = MediaCodecVideoConvertor.ConvertVideoParams.of(str2, file3, j2, i7, z, i8, i9, i5, i6, i10, i4, i3, j3, j5, j4, z2, j, u90Var, n0dVar);
            of.soundInfos.addAll(n0dVar.b0);
            boolean convertVideo = mediaCodecVideoConvertor.convertVideo(of);
            boolean z4 = n0dVar.W;
            if (!z4) {
                synchronized (x.b) {
                    z4 = n0dVar.W;
                }
            }
            if (g41.a) {
                tk4.b("time=" + (System.currentTimeMillis() - currentTimeMillis) + " canceled=" + z4);
            }
            sharedPreferences.edit().putBoolean("isPreviousOk", true).apply();
            long lastFrameTimestamp = mediaCodecVideoConvertor.getLastFrameTimestamp();
            boolean z5 = z4;
            long length = file3.length();
            if (!convertVideo && !z5) {
                z3 = false;
            } else {
                z3 = true;
            }
            n0d n0dVar2 = f27Var.b;
            boolean z6 = n0dVar2.X;
            if (z6) {
                n0dVar2.X = false;
            }
            cn.g3(new j17(x, z3, true, f27Var, file3, 1.0f, lastFrameTimestamp, z6, length));
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z04.run():void");
    }

    public z04(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
