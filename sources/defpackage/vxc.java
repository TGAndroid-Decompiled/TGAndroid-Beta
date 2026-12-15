package defpackage;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.zip.Inflater;
public final class vxc implements yob {
    public static final k73 e;
    public final v68 a = new v68();
    public final v68 b = new v68();
    public final uxc c;
    public Inflater d;

    static {
        zu5 zu5Var = bv5.b;
        e = new k73(-9223372036854775807L, -9223372036854775807L, li9.e);
    }

    public vxc(List list) {
        String[] split;
        int i;
        uxc uxcVar = new uxc();
        this.c = uxcVar;
        String trim = new String((byte[]) list.get(0), StandardCharsets.UTF_8).trim();
        String str = smc.a;
        for (String str2 : trim.split("\\r?\\n", -1)) {
            if (str2.startsWith("palette: ")) {
                String[] split2 = str2.substring(9).split(",", -1);
                uxcVar.f = new int[split2.length];
                for (int i2 = 0; i2 < split2.length; i2++) {
                    int[] iArr = uxcVar.f;
                    try {
                        i = Integer.parseInt(split2[i2].trim(), 16);
                    } catch (RuntimeException e2) {
                        nqd.g("VobsubParser", "Parsing color failed", e2);
                        i = 0;
                    }
                    iArr[i2] = i;
                }
            } else if (str2.startsWith("size: ")) {
                String[] split3 = str2.substring(6).trim().split("x", -1);
                if (split3.length != 2) {
                    nqd.f("VobsubParser", "Ignoring malformed IDX size line: '" + str2 + "'");
                } else {
                    try {
                        uxcVar.g = Integer.parseInt(split3[0]);
                        uxcVar.h = Integer.parseInt(split3[1]);
                        uxcVar.d = true;
                    } catch (RuntimeException e3) {
                        nqd.g("VobsubParser", "Parsing IDX failed", e3);
                    }
                }
            }
        }
    }

    @Override
    public final oob j(int i, int i2, byte[] bArr) {
        return ss9.c(this, bArr, i2);
    }

    @Override
    public final void m(byte[] r26, int r27, int r28, defpackage.xob r29, defpackage.ew2 r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vxc.m(byte[], int, int, xob, ew2):void");
    }

    @Override
    public final int p() {
        return 2;
    }

    @Override
    public final void reset() {
    }
}
