package defpackage;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.zip.Inflater;
public final class wte implements uyb {
    public static final i93 e;
    public final te8 a = new te8();
    public final te8 b = new te8();
    public final vte c;
    public Inflater d;

    static {
        vv4 vv4Var = t06.b;
        e = new i93(-9223372036854775807L, -9223372036854775807L, tq9.e);
    }

    public wte(List list) {
        String[] split;
        int i;
        vte vteVar = new vte();
        this.c = vteVar;
        String trim = new String((byte[]) list.get(0), StandardCharsets.UTF_8).trim();
        String str = ghe.a;
        for (String str2 : trim.split("\\r?\\n", -1)) {
            if (str2.startsWith("palette: ")) {
                String[] split2 = str2.substring(9).split(",", -1);
                vteVar.f = new int[split2.length];
                for (int i2 = 0; i2 < split2.length; i2++) {
                    int[] iArr = vteVar.f;
                    try {
                        i = Integer.parseInt(split2[i2].trim(), 16);
                    } catch (RuntimeException e2) {
                        rmf.h("VobsubParser", "Parsing color failed", e2);
                        i = 0;
                    }
                    iArr[i2] = i;
                }
            } else if (str2.startsWith("size: ")) {
                String[] split3 = str2.substring(6).trim().split("x", -1);
                if (split3.length != 2) {
                    rmf.g("VobsubParser", "Ignoring malformed IDX size line: '" + str2 + "'");
                } else {
                    try {
                        vteVar.g = Integer.parseInt(split3[0]);
                        vteVar.h = Integer.parseInt(split3[1]);
                        vteVar.d = true;
                    } catch (RuntimeException e3) {
                        rmf.h("VobsubParser", "Parsing IDX failed", e3);
                    }
                }
            }
        }
    }

    @Override
    public final jyb p(int i, int i2, byte[] bArr) {
        return ayb.d(this, bArr, i2);
    }

    @Override
    public final void u(byte[] r26, int r27, int r28, defpackage.tyb r29, defpackage.fy2 r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wte.u(byte[], int, int, tyb, fy2):void");
    }

    @Override
    public final int w() {
        return 2;
    }

    @Override
    public final void reset() {
    }
}
