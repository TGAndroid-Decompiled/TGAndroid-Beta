package defpackage;
public final class xge {
    public static final xge b = new xge((byte) 0);
    public static final xge c = new xge((byte) 1);
    public static final xge d = new xge((byte) 2);
    public static final xge e = new xge((byte) 3);
    public static final xge f = new xge((byte) 4);
    public static final xge g = new xge((byte) 5);
    public static final xge h = new xge((byte) 6);
    public static final xge i = new xge((byte) 7);
    public final byte a;

    public xge(byte b2) {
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
                                r4 = zee.REASON_INVALID;
                            }
                        } else {
                            r4 = zee.REASON_UPGRADE;
                        }
                    } else {
                        r4 = zee.REASON_MISSING;
                    }
                } else {
                    r4 = zee.REASON_UNKNOWN;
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
                                r4 = bfe.RESULT_SKIPPED;
                            }
                        } else {
                            r4 = bfe.RESULT_FAIL;
                        }
                    } else {
                        r4 = bfe.RESULT_SUCCESS;
                    }
                } else {
                    r4 = bfe.RESULT_UNKNOWN;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
            case 2:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 == 2) {
                            r4 = efe.CLASSIFICATION_ALL;
                        }
                    } else {
                        r4 = efe.CLASSIFICATION_NONE;
                    }
                } else {
                    r4 = efe.CLASSIFICATION_UNKNOWN;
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
                                r4 = ffe.LANDMARK_CONTOUR;
                            }
                        } else {
                            r4 = ffe.LANDMARK_ALL;
                        }
                    } else {
                        r4 = ffe.LANDMARK_NONE;
                    }
                } else {
                    r4 = ffe.LANDMARK_UNKNOWN;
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
                                r4 = gfe.MODE_SELFIE;
                            }
                        } else {
                            r4 = gfe.MODE_FAST;
                        }
                    } else {
                        r4 = gfe.MODE_ACCURATE;
                    }
                } else {
                    r4 = gfe.MODE_UNKNOWN;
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
                                r4 = lfe.FORMAT_MONOCHROME;
                            }
                        } else {
                            r4 = lfe.FORMAT_RGB8;
                        }
                    } else {
                        r4 = lfe.FORMAT_LUMINANCE;
                    }
                } else {
                    r4 = lfe.FORMAT_UNKNOWN;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
            case 6:
                switch (i2) {
                    case 0:
                        r4 = vpe.UNRECOGNIZED;
                        break;
                    case 1:
                        r4 = vpe.CODE_128;
                        break;
                    case 2:
                        r4 = vpe.CODE_39;
                        break;
                    case 3:
                        r4 = vpe.CODE_93;
                        break;
                    case 4:
                        r4 = vpe.CODABAR;
                        break;
                    case 5:
                        r4 = vpe.DATA_MATRIX;
                        break;
                    case 6:
                        r4 = vpe.EAN_13;
                        break;
                    case 7:
                        r4 = vpe.EAN_8;
                        break;
                    case 8:
                        r4 = vpe.ITF;
                        break;
                    case 9:
                        r4 = vpe.QR_CODE;
                        break;
                    case 10:
                        r4 = vpe.UPC_A;
                        break;
                    case 11:
                        r4 = vpe.UPC_E;
                        break;
                    case 12:
                        r4 = vpe.PDF417;
                        break;
                    case 13:
                        r4 = vpe.AZTEC;
                        break;
                    case 14:
                        r4 = vpe.DATABAR;
                        break;
                    case 16:
                        r4 = vpe.TEZ_CODE;
                        break;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
            default:
                switch (i2) {
                    case 0:
                        r4 = mqe.UNKNOWN_FORMAT;
                        break;
                    case 1:
                        r4 = mqe.CONTACT_INFO;
                        break;
                    case 2:
                        r4 = mqe.EMAIL;
                        break;
                    case 3:
                        r4 = mqe.ISBN;
                        break;
                    case 4:
                        r4 = mqe.PHONE;
                        break;
                    case 5:
                        r4 = mqe.PRODUCT;
                        break;
                    case 6:
                        r4 = mqe.SMS;
                        break;
                    case 7:
                        r4 = mqe.TEXT;
                        break;
                    case 8:
                        r4 = mqe.URL;
                        break;
                    case 9:
                        r4 = mqe.WIFI;
                        break;
                    case 10:
                        r4 = mqe.GEO;
                        break;
                    case 11:
                        r4 = mqe.CALENDAR_EVENT;
                        break;
                    case 12:
                        r4 = mqe.DRIVER_LICENSE;
                        break;
                    case 13:
                        r4 = mqe.BOARDING_PASS;
                        break;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
        }
    }
}
