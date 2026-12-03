package defpackage;
public final class ysd {
    public static final ysd b;
    public static final ysd c;
    public static final ysd d;
    public static final ysd e;
    public static final ysd f;
    public static final ysd h;
    public static final ysd n;
    public static final ysd r;
    public static final ysd s;
    public static final ysd[] w;
    public static final ysd[] x;
    public final byte a;
    ysd EF0;

    static {
        pwd pwdVar = pwd.DOUBLE;
        ysd ysdVar = new ysd("DOUBLE", 0, 0, 1, pwdVar);
        pwd pwdVar2 = pwd.FLOAT;
        ysd ysdVar2 = new ysd("FLOAT", 1, 1, 1, pwdVar2);
        pwd pwdVar3 = pwd.LONG;
        ysd ysdVar3 = new ysd("INT64", 2, 2, 1, pwdVar3);
        ysd ysdVar4 = new ysd("UINT64", 3, 3, 1, pwdVar3);
        pwd pwdVar4 = pwd.INT;
        ysd ysdVar5 = new ysd("INT32", 4, 4, 1, pwdVar4);
        ysd ysdVar6 = new ysd("FIXED64", 5, 5, 1, pwdVar3);
        ysd ysdVar7 = new ysd("FIXED32", 6, 6, 1, pwdVar4);
        pwd pwdVar5 = pwd.BOOLEAN;
        ysd ysdVar8 = new ysd("BOOL", 7, 7, 1, pwdVar5);
        pwd pwdVar6 = pwd.STRING;
        ysd ysdVar9 = new ysd("STRING", 8, 8, 1, pwdVar6);
        pwd pwdVar7 = pwd.MESSAGE;
        ysd ysdVar10 = new ysd("MESSAGE", 9, 9, 1, pwdVar7);
        b = ysdVar10;
        pwd pwdVar8 = pwd.BYTE_STRING;
        ysd ysdVar11 = new ysd("BYTES", 10, 10, 1, pwdVar8);
        ysd ysdVar12 = new ysd("UINT32", 11, 11, 1, pwdVar4);
        pwd pwdVar9 = pwd.ENUM;
        ysd ysdVar13 = new ysd("ENUM", 12, 12, 1, pwdVar9);
        c = ysdVar13;
        ysd ysdVar14 = new ysd("SFIXED32", 13, 13, 1, pwdVar4);
        ysd ysdVar15 = new ysd("SFIXED64", 14, 14, 1, pwdVar3);
        ysd ysdVar16 = new ysd("SINT32", 15, 15, 1, pwdVar4);
        ysd ysdVar17 = new ysd("SINT64", 16, 16, 1, pwdVar3);
        ysd ysdVar18 = new ysd("GROUP", 17, 17, 1, pwdVar7);
        d = ysdVar18;
        ysd ysdVar19 = new ysd("DOUBLE_LIST", 18, 18, 2, pwdVar);
        e = ysdVar19;
        ysd ysdVar20 = new ysd("FLOAT_LIST", 19, 19, 2, pwdVar2);
        ysd ysdVar21 = new ysd("INT64_LIST", 20, 20, 2, pwdVar3);
        ysd ysdVar22 = new ysd("UINT64_LIST", 21, 21, 2, pwdVar3);
        ysd ysdVar23 = new ysd("INT32_LIST", 22, 22, 2, pwdVar4);
        ysd ysdVar24 = new ysd("FIXED64_LIST", 23, 23, 2, pwdVar3);
        ysd ysdVar25 = new ysd("FIXED32_LIST", 24, 24, 2, pwdVar4);
        ysd ysdVar26 = new ysd("BOOL_LIST", 25, 25, 2, pwdVar5);
        ysd ysdVar27 = new ysd("STRING_LIST", 26, 26, 2, pwdVar6);
        ysd ysdVar28 = new ysd("MESSAGE_LIST", 27, 27, 2, pwdVar7);
        f = ysdVar28;
        ysd ysdVar29 = new ysd("BYTES_LIST", 28, 28, 2, pwdVar8);
        ysd ysdVar30 = new ysd("UINT32_LIST", 29, 29, 2, pwdVar4);
        ysd ysdVar31 = new ysd("ENUM_LIST", 30, 30, 2, pwdVar9);
        h = ysdVar31;
        ysd ysdVar32 = new ysd("SFIXED32_LIST", 31, 31, 2, pwdVar4);
        ysd ysdVar33 = new ysd("SFIXED64_LIST", 32, 32, 2, pwdVar3);
        ysd ysdVar34 = new ysd("SINT32_LIST", 33, 33, 2, pwdVar4);
        ysd ysdVar35 = new ysd("SINT64_LIST", 34, 34, 2, pwdVar3);
        ysd ysdVar36 = new ysd("DOUBLE_LIST_PACKED", 35, 35, 3, pwdVar);
        ysd ysdVar37 = new ysd("FLOAT_LIST_PACKED", 36, 36, 3, pwdVar2);
        ysd ysdVar38 = new ysd("INT64_LIST_PACKED", 37, 37, 3, pwdVar3);
        ysd ysdVar39 = new ysd("UINT64_LIST_PACKED", 38, 38, 3, pwdVar3);
        ysd ysdVar40 = new ysd("INT32_LIST_PACKED", 39, 39, 3, pwdVar4);
        ysd ysdVar41 = new ysd("FIXED64_LIST_PACKED", 40, 40, 3, pwdVar3);
        ysd ysdVar42 = new ysd("FIXED32_LIST_PACKED", 41, 41, 3, pwdVar4);
        ysd ysdVar43 = new ysd("BOOL_LIST_PACKED", 42, 42, 3, pwdVar5);
        ysd ysdVar44 = new ysd("UINT32_LIST_PACKED", 43, 43, 3, pwdVar4);
        ysd ysdVar45 = new ysd("ENUM_LIST_PACKED", 44, 44, 3, pwdVar9);
        n = ysdVar45;
        ysd ysdVar46 = new ysd("SFIXED32_LIST_PACKED", 45, 45, 3, pwdVar4);
        ysd ysdVar47 = new ysd("SFIXED64_LIST_PACKED", 46, 46, 3, pwdVar3);
        ysd ysdVar48 = new ysd("SINT32_LIST_PACKED", 47, 47, 3, pwdVar4);
        ysd ysdVar49 = new ysd("SINT64_LIST_PACKED", 48, 48, 3, pwdVar3);
        ysd ysdVar50 = new ysd("GROUP_LIST", 49, 49, 2, pwdVar7);
        r = ysdVar50;
        ysd ysdVar51 = new ysd("MAP", 50, 50, 4, pwd.VOID);
        s = ysdVar51;
        x = new ysd[]{ysdVar, ysdVar2, ysdVar3, ysdVar4, ysdVar5, ysdVar6, ysdVar7, ysdVar8, ysdVar9, ysdVar10, ysdVar11, ysdVar12, ysdVar13, ysdVar14, ysdVar15, ysdVar16, ysdVar17, ysdVar18, ysdVar19, ysdVar20, ysdVar21, ysdVar22, ysdVar23, ysdVar24, ysdVar25, ysdVar26, ysdVar27, ysdVar28, ysdVar29, ysdVar30, ysdVar31, ysdVar32, ysdVar33, ysdVar34, ysdVar35, ysdVar36, ysdVar37, ysdVar38, ysdVar39, ysdVar40, ysdVar41, ysdVar42, ysdVar43, ysdVar44, ysdVar45, ysdVar46, ysdVar47, ysdVar48, ysdVar49, ysdVar50, ysdVar51};
        ysd[] values = values();
        w = new ysd[values.length];
        for (ysd ysdVar52 : values) {
            w[ysdVar52.a] = ysdVar52;
        }
    }

    public ysd(String str, int i, int i2, int i3, pwd pwdVar) {
        this.a = i2;
        int i4 = ftd.a[op8.F(i3)];
        if (i4 == 1 || i4 == 2) {
            Class cls = pwdVar.a;
        }
        if (i3 == 1) {
            int i5 = ftd.b[pwdVar.ordinal()];
        }
    }

    public static ysd[] values() {
        return (ysd[]) x.clone();
    }
}
