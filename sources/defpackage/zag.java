package defpackage;
public final class zag {
    public static final zag b;
    public static final zag c;
    public static final zag[] d;
    public static final zag[] e;
    public final byte a;
    zag EF0;

    static {
        vfg vfgVar = vfg.DOUBLE;
        zag zagVar = new zag("DOUBLE", 0, 0, 1, vfgVar);
        vfg vfgVar2 = vfg.FLOAT;
        zag zagVar2 = new zag("FLOAT", 1, 1, 1, vfgVar2);
        vfg vfgVar3 = vfg.LONG;
        zag zagVar3 = new zag("INT64", 2, 2, 1, vfgVar3);
        zag zagVar4 = new zag("UINT64", 3, 3, 1, vfgVar3);
        vfg vfgVar4 = vfg.INT;
        zag zagVar5 = new zag("INT32", 4, 4, 1, vfgVar4);
        zag zagVar6 = new zag("FIXED64", 5, 5, 1, vfgVar3);
        zag zagVar7 = new zag("FIXED32", 6, 6, 1, vfgVar4);
        vfg vfgVar5 = vfg.BOOLEAN;
        zag zagVar8 = new zag("BOOL", 7, 7, 1, vfgVar5);
        vfg vfgVar6 = vfg.STRING;
        zag zagVar9 = new zag("STRING", 8, 8, 1, vfgVar6);
        vfg vfgVar7 = vfg.MESSAGE;
        zag zagVar10 = new zag("MESSAGE", 9, 9, 1, vfgVar7);
        vfg vfgVar8 = vfg.BYTE_STRING;
        zag zagVar11 = new zag("BYTES", 10, 10, 1, vfgVar8);
        zag zagVar12 = new zag("UINT32", 11, 11, 1, vfgVar4);
        vfg vfgVar9 = vfg.ENUM;
        zag zagVar13 = new zag("ENUM", 12, 12, 1, vfgVar9);
        zag zagVar14 = new zag("SFIXED32", 13, 13, 1, vfgVar4);
        zag zagVar15 = new zag("SFIXED64", 14, 14, 1, vfgVar3);
        zag zagVar16 = new zag("SINT32", 15, 15, 1, vfgVar4);
        zag zagVar17 = new zag("SINT64", 16, 16, 1, vfgVar3);
        zag zagVar18 = new zag("GROUP", 17, 17, 1, vfgVar7);
        zag zagVar19 = new zag("DOUBLE_LIST", 18, 18, 2, vfgVar);
        zag zagVar20 = new zag("FLOAT_LIST", 19, 19, 2, vfgVar2);
        zag zagVar21 = new zag("INT64_LIST", 20, 20, 2, vfgVar3);
        zag zagVar22 = new zag("UINT64_LIST", 21, 21, 2, vfgVar3);
        zag zagVar23 = new zag("INT32_LIST", 22, 22, 2, vfgVar4);
        zag zagVar24 = new zag("FIXED64_LIST", 23, 23, 2, vfgVar3);
        zag zagVar25 = new zag("FIXED32_LIST", 24, 24, 2, vfgVar4);
        zag zagVar26 = new zag("BOOL_LIST", 25, 25, 2, vfgVar5);
        zag zagVar27 = new zag("STRING_LIST", 26, 26, 2, vfgVar6);
        zag zagVar28 = new zag("MESSAGE_LIST", 27, 27, 2, vfgVar7);
        zag zagVar29 = new zag("BYTES_LIST", 28, 28, 2, vfgVar8);
        zag zagVar30 = new zag("UINT32_LIST", 29, 29, 2, vfgVar4);
        zag zagVar31 = new zag("ENUM_LIST", 30, 30, 2, vfgVar9);
        zag zagVar32 = new zag("SFIXED32_LIST", 31, 31, 2, vfgVar4);
        zag zagVar33 = new zag("SFIXED64_LIST", 32, 32, 2, vfgVar3);
        zag zagVar34 = new zag("SINT32_LIST", 33, 33, 2, vfgVar4);
        zag zagVar35 = new zag("SINT64_LIST", 34, 34, 2, vfgVar3);
        zag zagVar36 = new zag("DOUBLE_LIST_PACKED", 35, 35, 3, vfgVar);
        b = zagVar36;
        zag zagVar37 = new zag("FLOAT_LIST_PACKED", 36, 36, 3, vfgVar2);
        zag zagVar38 = new zag("INT64_LIST_PACKED", 37, 37, 3, vfgVar3);
        zag zagVar39 = new zag("UINT64_LIST_PACKED", 38, 38, 3, vfgVar3);
        zag zagVar40 = new zag("INT32_LIST_PACKED", 39, 39, 3, vfgVar4);
        zag zagVar41 = new zag("FIXED64_LIST_PACKED", 40, 40, 3, vfgVar3);
        zag zagVar42 = new zag("FIXED32_LIST_PACKED", 41, 41, 3, vfgVar4);
        zag zagVar43 = new zag("BOOL_LIST_PACKED", 42, 42, 3, vfgVar5);
        zag zagVar44 = new zag("UINT32_LIST_PACKED", 43, 43, 3, vfgVar4);
        zag zagVar45 = new zag("ENUM_LIST_PACKED", 44, 44, 3, vfgVar9);
        zag zagVar46 = new zag("SFIXED32_LIST_PACKED", 45, 45, 3, vfgVar4);
        zag zagVar47 = new zag("SFIXED64_LIST_PACKED", 46, 46, 3, vfgVar3);
        zag zagVar48 = new zag("SINT32_LIST_PACKED", 47, 47, 3, vfgVar4);
        zag zagVar49 = new zag("SINT64_LIST_PACKED", 48, 48, 3, vfgVar3);
        c = zagVar49;
        e = new zag[]{zagVar, zagVar2, zagVar3, zagVar4, zagVar5, zagVar6, zagVar7, zagVar8, zagVar9, zagVar10, zagVar11, zagVar12, zagVar13, zagVar14, zagVar15, zagVar16, zagVar17, zagVar18, zagVar19, zagVar20, zagVar21, zagVar22, zagVar23, zagVar24, zagVar25, zagVar26, zagVar27, zagVar28, zagVar29, zagVar30, zagVar31, zagVar32, zagVar33, zagVar34, zagVar35, zagVar36, zagVar37, zagVar38, zagVar39, zagVar40, zagVar41, zagVar42, zagVar43, zagVar44, zagVar45, zagVar46, zagVar47, zagVar48, zagVar49, new zag("GROUP_LIST", 49, 49, 2, vfgVar7), new zag("MAP", 50, 50, 4, vfg.VOID)};
        zag[] values = values();
        d = new zag[values.length];
        for (zag zagVar50 : values) {
            d[zagVar50.a] = zagVar50;
        }
    }

    public zag(String str, int i, int i2, int i3, vfg vfgVar) {
        this.a = i2;
        int i4 = i3 - 1;
        if (i4 != 1) {
            if (i4 == 3) {
                Class cls = vfgVar.a;
            }
        } else {
            Class cls2 = vfgVar.a;
        }
        if (i3 == 1) {
            vfg vfgVar2 = vfg.VOID;
            vfgVar.ordinal();
        }
    }

    public static zag[] values() {
        return (zag[]) e.clone();
    }
}
