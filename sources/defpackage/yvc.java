package defpackage;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.zip.Inflater;
public final class yvc implements fnb {
    public static final y63 e;
    public final z58 a = new z58();
    public final z58 b = new z58();
    public final xvc c;
    public Inflater d;

    static {
        au5 au5Var = cu5.b;
        e = new y63(-9223372036854775807L, -9223372036854775807L, mh9.e);
    }

    public yvc(List list) {
        String[] split;
        int i;
        xvc xvcVar = new xvc();
        this.c = xvcVar;
        String trim = new String((byte[]) list.get(0), StandardCharsets.UTF_8).trim();
        String str = wkc.a;
        for (String str2 : trim.split("\\r?\\n", -1)) {
            if (str2.startsWith("palette: ")) {
                String[] split2 = str2.substring(9).split(",", -1);
                xvcVar.f = new int[split2.length];
                for (int i2 = 0; i2 < split2.length; i2++) {
                    int[] iArr = xvcVar.f;
                    try {
                        i = Integer.parseInt(split2[i2].trim(), 16);
                    } catch (RuntimeException e2) {
                        ood.g("VobsubParser", "Parsing color failed", e2);
                        i = 0;
                    }
                    iArr[i2] = i;
                }
            } else if (str2.startsWith("size: ")) {
                String[] split3 = str2.substring(6).trim().split("x", -1);
                if (split3.length != 2) {
                    ood.f("VobsubParser", "Ignoring malformed IDX size line: '" + str2 + "'");
                } else {
                    try {
                        xvcVar.g = Integer.parseInt(split3[0]);
                        xvcVar.h = Integer.parseInt(split3[1]);
                        xvcVar.d = true;
                    } catch (RuntimeException e3) {
                        ood.g("VobsubParser", "Parsing IDX failed", e3);
                    }
                }
            }
        }
    }

    @Override
    public final vmb h(int i, int i2, byte[] bArr) {
        return op9.c(this, bArr, i2);
    }

    @Override
    public final void m(byte[] r26, int r27, int r28, defpackage.enb r29, defpackage.uv2 r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yvc.m(byte[], int, int, enb, uv2):void");
    }

    @Override
    public final int r() {
        return 2;
    }

    @Override
    public final void reset() {
    }
}
