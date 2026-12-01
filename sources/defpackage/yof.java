package defpackage;
public final class yof {
    public static final yof b;
    public static final yof c;
    public static final yof[] d;
    public static final yof[] e;
    public final byte a;
    yof EF0;

    static {
        tpf tpfVar = tpf.DOUBLE;
        yof yofVar = new yof("DOUBLE", 0, 0, 1, tpfVar);
        tpf tpfVar2 = tpf.FLOAT;
        yof yofVar2 = new yof("FLOAT", 1, 1, 1, tpfVar2);
        tpf tpfVar3 = tpf.LONG;
        yof yofVar3 = new yof("INT64", 2, 2, 1, tpfVar3);
        yof yofVar4 = new yof("UINT64", 3, 3, 1, tpfVar3);
        tpf tpfVar4 = tpf.INT;
        yof yofVar5 = new yof("INT32", 4, 4, 1, tpfVar4);
        yof yofVar6 = new yof("FIXED64", 5, 5, 1, tpfVar3);
        yof yofVar7 = new yof("FIXED32", 6, 6, 1, tpfVar4);
        tpf tpfVar5 = tpf.BOOLEAN;
        yof yofVar8 = new yof("BOOL", 7, 7, 1, tpfVar5);
        tpf tpfVar6 = tpf.STRING;
        yof yofVar9 = new yof("STRING", 8, 8, 1, tpfVar6);
        tpf tpfVar7 = tpf.MESSAGE;
        yof yofVar10 = new yof("MESSAGE", 9, 9, 1, tpfVar7);
        tpf tpfVar8 = tpf.BYTE_STRING;
        yof yofVar11 = new yof("BYTES", 10, 10, 1, tpfVar8);
        yof yofVar12 = new yof("UINT32", 11, 11, 1, tpfVar4);
        tpf tpfVar9 = tpf.ENUM;
        yof yofVar13 = new yof("ENUM", 12, 12, 1, tpfVar9);
        yof yofVar14 = new yof("SFIXED32", 13, 13, 1, tpfVar4);
        yof yofVar15 = new yof("SFIXED64", 14, 14, 1, tpfVar3);
        yof yofVar16 = new yof("SINT32", 15, 15, 1, tpfVar4);
        yof yofVar17 = new yof("SINT64", 16, 16, 1, tpfVar3);
        yof yofVar18 = new yof("GROUP", 17, 17, 1, tpfVar7);
        yof yofVar19 = new yof("DOUBLE_LIST", 18, 18, 2, tpfVar);
        yof yofVar20 = new yof("FLOAT_LIST", 19, 19, 2, tpfVar2);
        yof yofVar21 = new yof("INT64_LIST", 20, 20, 2, tpfVar3);
        yof yofVar22 = new yof("UINT64_LIST", 21, 21, 2, tpfVar3);
        yof yofVar23 = new yof("INT32_LIST", 22, 22, 2, tpfVar4);
        yof yofVar24 = new yof("FIXED64_LIST", 23, 23, 2, tpfVar3);
        yof yofVar25 = new yof("FIXED32_LIST", 24, 24, 2, tpfVar4);
        yof yofVar26 = new yof("BOOL_LIST", 25, 25, 2, tpfVar5);
        yof yofVar27 = new yof("STRING_LIST", 26, 26, 2, tpfVar6);
        yof yofVar28 = new yof("MESSAGE_LIST", 27, 27, 2, tpfVar7);
        yof yofVar29 = new yof("BYTES_LIST", 28, 28, 2, tpfVar8);
        yof yofVar30 = new yof("UINT32_LIST", 29, 29, 2, tpfVar4);
        yof yofVar31 = new yof("ENUM_LIST", 30, 30, 2, tpfVar9);
        yof yofVar32 = new yof("SFIXED32_LIST", 31, 31, 2, tpfVar4);
        yof yofVar33 = new yof("SFIXED64_LIST", 32, 32, 2, tpfVar3);
        yof yofVar34 = new yof("SINT32_LIST", 33, 33, 2, tpfVar4);
        yof yofVar35 = new yof("SINT64_LIST", 34, 34, 2, tpfVar3);
        yof yofVar36 = new yof("DOUBLE_LIST_PACKED", 35, 35, 3, tpfVar);
        b = yofVar36;
        yof yofVar37 = new yof("FLOAT_LIST_PACKED", 36, 36, 3, tpfVar2);
        yof yofVar38 = new yof("INT64_LIST_PACKED", 37, 37, 3, tpfVar3);
        yof yofVar39 = new yof("UINT64_LIST_PACKED", 38, 38, 3, tpfVar3);
        yof yofVar40 = new yof("INT32_LIST_PACKED", 39, 39, 3, tpfVar4);
        yof yofVar41 = new yof("FIXED64_LIST_PACKED", 40, 40, 3, tpfVar3);
        yof yofVar42 = new yof("FIXED32_LIST_PACKED", 41, 41, 3, tpfVar4);
        yof yofVar43 = new yof("BOOL_LIST_PACKED", 42, 42, 3, tpfVar5);
        yof yofVar44 = new yof("UINT32_LIST_PACKED", 43, 43, 3, tpfVar4);
        yof yofVar45 = new yof("ENUM_LIST_PACKED", 44, 44, 3, tpfVar9);
        yof yofVar46 = new yof("SFIXED32_LIST_PACKED", 45, 45, 3, tpfVar4);
        yof yofVar47 = new yof("SFIXED64_LIST_PACKED", 46, 46, 3, tpfVar3);
        yof yofVar48 = new yof("SINT32_LIST_PACKED", 47, 47, 3, tpfVar4);
        yof yofVar49 = new yof("SINT64_LIST_PACKED", 48, 48, 3, tpfVar3);
        c = yofVar49;
        e = new yof[]{yofVar, yofVar2, yofVar3, yofVar4, yofVar5, yofVar6, yofVar7, yofVar8, yofVar9, yofVar10, yofVar11, yofVar12, yofVar13, yofVar14, yofVar15, yofVar16, yofVar17, yofVar18, yofVar19, yofVar20, yofVar21, yofVar22, yofVar23, yofVar24, yofVar25, yofVar26, yofVar27, yofVar28, yofVar29, yofVar30, yofVar31, yofVar32, yofVar33, yofVar34, yofVar35, yofVar36, yofVar37, yofVar38, yofVar39, yofVar40, yofVar41, yofVar42, yofVar43, yofVar44, yofVar45, yofVar46, yofVar47, yofVar48, yofVar49, new yof("GROUP_LIST", 49, 49, 2, tpfVar7), new yof("MAP", 50, 50, 4, tpf.VOID)};
        yof[] values = values();
        d = new yof[values.length];
        for (yof yofVar50 : values) {
            d[yofVar50.a] = yofVar50;
        }
    }

    public yof(String str, int i, int i2, int i3, tpf tpfVar) {
        this.a = i2;
        int i4 = i3 - 1;
        if (i4 != 1) {
            if (i4 == 3) {
                Class cls = tpfVar.a;
            }
        } else {
            Class cls2 = tpfVar.a;
        }
        if (i3 == 1) {
            tpf tpfVar2 = tpf.VOID;
            tpfVar.ordinal();
        }
    }

    public static yof[] values() {
        return (yof[]) e.clone();
    }
}
