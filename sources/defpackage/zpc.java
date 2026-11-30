package defpackage;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.zip.Inflater;
public final class zpc implements ihb {
    public static final y43 e;
    public final b08 a = new b08();
    public final b08 b = new b08();
    public final ypc c;
    public Inflater d;

    static {
        mp5 mp5Var = op5.b;
        e = new y43(-9223372036854775807L, -9223372036854775807L, rb9.e);
    }

    public zpc(List list) {
        String[] split;
        int i;
        ypc ypcVar = new ypc();
        this.c = ypcVar;
        String trim = new String((byte[]) list.get(0), StandardCharsets.UTF_8).trim();
        String str = xec.a;
        for (String str2 : trim.split("\\r?\\n", -1)) {
            if (str2.startsWith("palette: ")) {
                String[] split2 = str2.substring(9).split(",", -1);
                ypcVar.f = new int[split2.length];
                for (int i2 = 0; i2 < split2.length; i2++) {
                    int[] iArr = ypcVar.f;
                    try {
                        i = Integer.parseInt(split2[i2].trim(), 16);
                    } catch (RuntimeException e2) {
                        bid.g("VobsubParser", "Parsing color failed", e2);
                        i = 0;
                    }
                    iArr[i2] = i;
                }
            } else if (str2.startsWith("size: ")) {
                String[] split3 = str2.substring(6).trim().split("x", -1);
                if (split3.length != 2) {
                    bid.f("VobsubParser", "Ignoring malformed IDX size line: '" + str2 + "'");
                } else {
                    try {
                        ypcVar.g = Integer.parseInt(split3[0]);
                        ypcVar.h = Integer.parseInt(split3[1]);
                        ypcVar.d = true;
                    } catch (RuntimeException e3) {
                        bid.g("VobsubParser", "Parsing IDX failed", e3);
                    }
                }
            }
        }
    }

    @Override
    public final ygb j(int i, int i2, byte[] bArr) {
        return ck9.c(this, bArr, i2);
    }

    @Override
    public final void l(byte[] r26, int r27, int r28, defpackage.hhb r29, defpackage.xt2 r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zpc.l(byte[], int, int, hhb, xt2):void");
    }

    @Override
    public final int s() {
        return 2;
    }

    @Override
    public final void reset() {
    }
}
