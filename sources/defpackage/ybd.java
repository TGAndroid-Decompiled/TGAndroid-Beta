package defpackage;
public class ybd {
    public static final ubd c;
    public static final vbd d;
    public static final wbd e;
    public static final ybd[] f;
    public final zbd a;
    public final byte b;
    ybd EF0;
    ybd EF1;
    ybd EF2;

    static {
        ybd ybdVar = new ybd("DOUBLE", 0, zbd.d, 1);
        ybd ybdVar2 = new ybd("FLOAT", 1, zbd.c, 5);
        zbd zbdVar = zbd.b;
        ybd ybdVar3 = new ybd("INT64", 2, zbdVar, 0);
        ybd ybdVar4 = new ybd("UINT64", 3, zbdVar, 0);
        zbd zbdVar2 = zbd.a;
        ybd ybdVar5 = new ybd("INT32", 4, zbdVar2, 0);
        ybd ybdVar6 = new ybd("FIXED64", 5, zbdVar, 1);
        ybd ybdVar7 = new ybd("FIXED32", 6, zbdVar2, 5);
        ybd ybdVar8 = new ybd("BOOL", 7, zbd.e, 0);
        ?? ybdVar9 = new ybd("STRING", 8, zbd.f, 2);
        c = ybdVar9;
        zbd zbdVar3 = zbd.r;
        ?? ybdVar10 = new ybd("GROUP", 9, zbdVar3, 3);
        d = ybdVar10;
        ?? ybdVar11 = new ybd("MESSAGE", 10, zbdVar3, 2);
        e = ybdVar11;
        f = new ybd[]{ybdVar, ybdVar2, ybdVar3, ybdVar4, ybdVar5, ybdVar6, ybdVar7, ybdVar8, ybdVar9, ybdVar10, ybdVar11, new ybd("BYTES", 11, zbd.h, 2), new ybd("UINT32", 12, zbdVar2, 0), new ybd("ENUM", 13, zbd.n, 0), new ybd("SFIXED32", 14, zbdVar2, 5), new ybd("SFIXED64", 15, zbdVar, 1), new ybd("SINT32", 16, zbdVar2, 0), new ybd("SINT64", 17, zbdVar, 0)};
    }

    public ybd(String str, int i, zbd zbdVar, int i2) {
        this.a = zbdVar;
        this.b = i2;
    }

    public static ybd valueOf(String str) {
        return (ybd) Enum.valueOf(ybd.class, str);
    }

    public static ybd[] values() {
        return (ybd[]) f.clone();
    }
}
