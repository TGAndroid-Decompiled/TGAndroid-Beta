package defpackage;
public final class wie {
    public static final wie b = new wie((byte) 0);
    public static final wie c = new wie((byte) 1);
    public static final wie d = new wie((byte) 2);
    public static final wie e = new wie((byte) 3);
    public static final wie f = new wie((byte) 4);
    public static final wie g = new wie((byte) 5);
    public static final wie h = new wie((byte) 6);
    public static final wie i = new wie((byte) 7);
    public final byte a;

    public wie(byte b2) {
        this.a = b2;
    }

    public final boolean a(int i2) {
        Enum r4 = null;
        switch (this.a) {
            case 0:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 == 3) {
                                r4 = yge.REASON_INVALID;
                            }
                        } else {
                            r4 = yge.REASON_UPGRADE;
                        }
                    } else {
                        r4 = yge.REASON_MISSING;
                    }
                } else {
                    r4 = yge.REASON_UNKNOWN;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
            case 1:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 == 3) {
                                r4 = ahe.RESULT_SKIPPED;
                            }
                        } else {
                            r4 = ahe.RESULT_FAIL;
                        }
                    } else {
                        r4 = ahe.RESULT_SUCCESS;
                    }
                } else {
                    r4 = ahe.RESULT_UNKNOWN;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
            case 2:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 == 2) {
                            r4 = dhe.CLASSIFICATION_ALL;
                        }
                    } else {
                        r4 = dhe.CLASSIFICATION_NONE;
                    }
                } else {
                    r4 = dhe.CLASSIFICATION_UNKNOWN;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
            case 3:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 == 3) {
                                r4 = ehe.LANDMARK_CONTOUR;
                            }
                        } else {
                            r4 = ehe.LANDMARK_ALL;
                        }
                    } else {
                        r4 = ehe.LANDMARK_NONE;
                    }
                } else {
                    r4 = ehe.LANDMARK_UNKNOWN;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
            case 4:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 == 3) {
                                r4 = fhe.MODE_SELFIE;
                            }
                        } else {
                            r4 = fhe.MODE_FAST;
                        }
                    } else {
                        r4 = fhe.MODE_ACCURATE;
                    }
                } else {
                    r4 = fhe.MODE_UNKNOWN;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
            case 5:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 == 3) {
                                r4 = khe.FORMAT_MONOCHROME;
                            }
                        } else {
                            r4 = khe.FORMAT_RGB8;
                        }
                    } else {
                        r4 = khe.FORMAT_LUMINANCE;
                    }
                } else {
                    r4 = khe.FORMAT_UNKNOWN;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
            case 6:
                switch (i2) {
                    case 0:
                        r4 = ure.UNRECOGNIZED;
                        break;
                    case 1:
                        r4 = ure.CODE_128;
                        break;
                    case 2:
                        r4 = ure.CODE_39;
                        break;
                    case 3:
                        r4 = ure.CODE_93;
                        break;
                    case 4:
                        r4 = ure.CODABAR;
                        break;
                    case 5:
                        r4 = ure.DATA_MATRIX;
                        break;
                    case 6:
                        r4 = ure.EAN_13;
                        break;
                    case 7:
                        r4 = ure.EAN_8;
                        break;
                    case 8:
                        r4 = ure.ITF;
                        break;
                    case 9:
                        r4 = ure.QR_CODE;
                        break;
                    case 10:
                        r4 = ure.UPC_A;
                        break;
                    case 11:
                        r4 = ure.UPC_E;
                        break;
                    case 12:
                        r4 = ure.PDF417;
                        break;
                    case 13:
                        r4 = ure.AZTEC;
                        break;
                    case 14:
                        r4 = ure.DATABAR;
                        break;
                    case 16:
                        r4 = ure.TEZ_CODE;
                        break;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
            default:
                switch (i2) {
                    case 0:
                        r4 = lse.UNKNOWN_FORMAT;
                        break;
                    case 1:
                        r4 = lse.CONTACT_INFO;
                        break;
                    case 2:
                        r4 = lse.EMAIL;
                        break;
                    case 3:
                        r4 = lse.ISBN;
                        break;
                    case 4:
                        r4 = lse.PHONE;
                        break;
                    case 5:
                        r4 = lse.PRODUCT;
                        break;
                    case 6:
                        r4 = lse.SMS;
                        break;
                    case 7:
                        r4 = lse.TEXT;
                        break;
                    case 8:
                        r4 = lse.URL;
                        break;
                    case 9:
                        r4 = lse.WIFI;
                        break;
                    case 10:
                        r4 = lse.GEO;
                        break;
                    case 11:
                        r4 = lse.CALENDAR_EVENT;
                        break;
                    case 12:
                        r4 = lse.DRIVER_LICENSE;
                        break;
                    case 13:
                        r4 = lse.BOARDING_PASS;
                        break;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
        }
    }
}
