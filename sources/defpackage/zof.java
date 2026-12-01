package defpackage;
public final class zof {
    public static final zof b;
    public static final zof c;
    public static final zof[] d;
    public static final zof[] e;
    public final byte a;
    zof EF0;

    static {
        upf upfVar = upf.DOUBLE;
        zof zofVar = new zof("DOUBLE", 0, 0, 1, upfVar);
        upf upfVar2 = upf.FLOAT;
        zof zofVar2 = new zof("FLOAT", 1, 1, 1, upfVar2);
        upf upfVar3 = upf.LONG;
        zof zofVar3 = new zof("INT64", 2, 2, 1, upfVar3);
        zof zofVar4 = new zof("UINT64", 3, 3, 1, upfVar3);
        upf upfVar4 = upf.INT;
        zof zofVar5 = new zof("INT32", 4, 4, 1, upfVar4);
        zof zofVar6 = new zof("FIXED64", 5, 5, 1, upfVar3);
        zof zofVar7 = new zof("FIXED32", 6, 6, 1, upfVar4);
        upf upfVar5 = upf.BOOLEAN;
        zof zofVar8 = new zof("BOOL", 7, 7, 1, upfVar5);
        upf upfVar6 = upf.STRING;
        zof zofVar9 = new zof("STRING", 8, 8, 1, upfVar6);
        upf upfVar7 = upf.MESSAGE;
        zof zofVar10 = new zof("MESSAGE", 9, 9, 1, upfVar7);
        upf upfVar8 = upf.BYTE_STRING;
        zof zofVar11 = new zof("BYTES", 10, 10, 1, upfVar8);
        zof zofVar12 = new zof("UINT32", 11, 11, 1, upfVar4);
        upf upfVar9 = upf.ENUM;
        zof zofVar13 = new zof("ENUM", 12, 12, 1, upfVar9);
        zof zofVar14 = new zof("SFIXED32", 13, 13, 1, upfVar4);
        zof zofVar15 = new zof("SFIXED64", 14, 14, 1, upfVar3);
        zof zofVar16 = new zof("SINT32", 15, 15, 1, upfVar4);
        zof zofVar17 = new zof("SINT64", 16, 16, 1, upfVar3);
        zof zofVar18 = new zof("GROUP", 17, 17, 1, upfVar7);
        zof zofVar19 = new zof("DOUBLE_LIST", 18, 18, 2, upfVar);
        zof zofVar20 = new zof("FLOAT_LIST", 19, 19, 2, upfVar2);
        zof zofVar21 = new zof("INT64_LIST", 20, 20, 2, upfVar3);
        zof zofVar22 = new zof("UINT64_LIST", 21, 21, 2, upfVar3);
        zof zofVar23 = new zof("INT32_LIST", 22, 22, 2, upfVar4);
        zof zofVar24 = new zof("FIXED64_LIST", 23, 23, 2, upfVar3);
        zof zofVar25 = new zof("FIXED32_LIST", 24, 24, 2, upfVar4);
        zof zofVar26 = new zof("BOOL_LIST", 25, 25, 2, upfVar5);
        zof zofVar27 = new zof("STRING_LIST", 26, 26, 2, upfVar6);
        zof zofVar28 = new zof("MESSAGE_LIST", 27, 27, 2, upfVar7);
        zof zofVar29 = new zof("BYTES_LIST", 28, 28, 2, upfVar8);
        zof zofVar30 = new zof("UINT32_LIST", 29, 29, 2, upfVar4);
        zof zofVar31 = new zof("ENUM_LIST", 30, 30, 2, upfVar9);
        zof zofVar32 = new zof("SFIXED32_LIST", 31, 31, 2, upfVar4);
        zof zofVar33 = new zof("SFIXED64_LIST", 32, 32, 2, upfVar3);
        zof zofVar34 = new zof("SINT32_LIST", 33, 33, 2, upfVar4);
        zof zofVar35 = new zof("SINT64_LIST", 34, 34, 2, upfVar3);
        zof zofVar36 = new zof("DOUBLE_LIST_PACKED", 35, 35, 3, upfVar);
        b = zofVar36;
        zof zofVar37 = new zof("FLOAT_LIST_PACKED", 36, 36, 3, upfVar2);
        zof zofVar38 = new zof("INT64_LIST_PACKED", 37, 37, 3, upfVar3);
        zof zofVar39 = new zof("UINT64_LIST_PACKED", 38, 38, 3, upfVar3);
        zof zofVar40 = new zof("INT32_LIST_PACKED", 39, 39, 3, upfVar4);
        zof zofVar41 = new zof("FIXED64_LIST_PACKED", 40, 40, 3, upfVar3);
        zof zofVar42 = new zof("FIXED32_LIST_PACKED", 41, 41, 3, upfVar4);
        zof zofVar43 = new zof("BOOL_LIST_PACKED", 42, 42, 3, upfVar5);
        zof zofVar44 = new zof("UINT32_LIST_PACKED", 43, 43, 3, upfVar4);
        zof zofVar45 = new zof("ENUM_LIST_PACKED", 44, 44, 3, upfVar9);
        zof zofVar46 = new zof("SFIXED32_LIST_PACKED", 45, 45, 3, upfVar4);
        zof zofVar47 = new zof("SFIXED64_LIST_PACKED", 46, 46, 3, upfVar3);
        zof zofVar48 = new zof("SINT32_LIST_PACKED", 47, 47, 3, upfVar4);
        zof zofVar49 = new zof("SINT64_LIST_PACKED", 48, 48, 3, upfVar3);
        c = zofVar49;
        e = new zof[]{zofVar, zofVar2, zofVar3, zofVar4, zofVar5, zofVar6, zofVar7, zofVar8, zofVar9, zofVar10, zofVar11, zofVar12, zofVar13, zofVar14, zofVar15, zofVar16, zofVar17, zofVar18, zofVar19, zofVar20, zofVar21, zofVar22, zofVar23, zofVar24, zofVar25, zofVar26, zofVar27, zofVar28, zofVar29, zofVar30, zofVar31, zofVar32, zofVar33, zofVar34, zofVar35, zofVar36, zofVar37, zofVar38, zofVar39, zofVar40, zofVar41, zofVar42, zofVar43, zofVar44, zofVar45, zofVar46, zofVar47, zofVar48, zofVar49, new zof("GROUP_LIST", 49, 49, 2, upfVar7), new zof("MAP", 50, 50, 4, upf.VOID)};
        zof[] values = values();
        d = new zof[values.length];
        for (zof zofVar50 : values) {
            d[zofVar50.a] = zofVar50;
        }
    }

    public zof(String str, int i, int i2, int i3, upf upfVar) {
        this.a = i2;
        int i4 = i3 - 1;
        if (i4 != 1) {
            if (i4 == 3) {
                Class cls = upfVar.a;
            }
        } else {
            Class cls2 = upfVar.a;
        }
        if (i3 == 1) {
            upf upfVar2 = upf.VOID;
            upfVar.ordinal();
        }
    }

    public static zof[] values() {
        return (zof[]) e.clone();
    }
}
