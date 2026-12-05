package defpackage;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.zip.Inflater;
public final class yuc implements bmb {
    public static final o63 e;
    public final l48 a = new l48();
    public final l48 b = new l48();
    public final xuc c;
    public Inflater d;

    static {
        ps5 ps5Var = rs5.b;
        e = new o63(-9223372036854775807L, -9223372036854775807L, yf9.e);
    }

    public yuc(List list) {
        String[] split;
        int i;
        xuc xucVar = new xuc();
        this.c = xucVar;
        String trim = new String((byte[]) list.get(0), StandardCharsets.UTF_8).trim();
        String str = wjc.a;
        for (String str2 : trim.split("\\r?\\n", -1)) {
            if (str2.startsWith("palette: ")) {
                String[] split2 = str2.substring(9).split(",", -1);
                xucVar.f = new int[split2.length];
                for (int i2 = 0; i2 < split2.length; i2++) {
                    int[] iArr = xucVar.f;
                    try {
                        i = Integer.parseInt(split2[i2].trim(), 16);
                    } catch (RuntimeException e2) {
                        qnd.g("VobsubParser", "Parsing color failed", e2);
                        i = 0;
                    }
                    iArr[i2] = i;
                }
            } else if (str2.startsWith("size: ")) {
                String[] split3 = str2.substring(6).trim().split("x", -1);
                if (split3.length != 2) {
                    qnd.f("VobsubParser", "Ignoring malformed IDX size line: '" + str2 + "'");
                } else {
                    try {
                        xucVar.g = Integer.parseInt(split3[0]);
                        xucVar.h = Integer.parseInt(split3[1]);
                        xucVar.d = true;
                    } catch (RuntimeException e3) {
                        qnd.g("VobsubParser", "Parsing IDX failed", e3);
                    }
                }
            }
        }
    }

    @Override
    public final rlb l(int i, int i2, byte[] bArr) {
        return io9.c(this, bArr, i2);
    }

    @Override
    public final void m(byte[] r26, int r27, int r28, defpackage.amb r29, defpackage.kv2 r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yuc.m(byte[], int, int, amb, kv2):void");
    }

    @Override
    public final int p() {
        return 2;
    }

    @Override
    public final void reset() {
    }
}
