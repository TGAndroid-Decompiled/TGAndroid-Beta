package defpackage;

import android.content.SharedPreferences;
import android.graphics.RectF;
import android.media.MediaMetadataRetriever;
import android.opengl.Matrix;
import android.text.SpannableStringBuilder;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
public abstract class zo6 {
    public static int A(float f, int i, int i2) {
        return (i - pm.M(f)) - i2;
    }

    public static String B(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        return "FAILED";
                    }
                    throw null;
                }
                return "PENDING";
            }
            return "CANCELLED";
        }
        return "PAID";
    }

    public static int C(String str) {
        if (str != null) {
            if (str.equals("GET")) {
                return 1;
            }
            if (str.equals("PUT")) {
                return 2;
            }
            if (str.equals("POST")) {
                return 3;
            }
            if (str.equals("DELETE")) {
                return 4;
            }
            if (str.equals("HEAD")) {
                return 5;
            }
            if (str.equals("OPTIONS")) {
                return 6;
            }
            if (str.equals("TRACE")) {
                return 7;
            }
            if (str.equals("CONNECT")) {
                return 8;
            }
            if (str.equals("PATCH")) {
                return 9;
            }
            if (str.equals("PROPFIND")) {
                return 10;
            }
            if (str.equals("PROPPATCH")) {
                return 11;
            }
            if (str.equals("MKCOL")) {
                return 12;
            }
            if (str.equals("MOVE")) {
                return 13;
            }
            if (str.equals("COPY")) {
                return 14;
            }
            if (str.equals("LOCK")) {
                return 15;
            }
            if (str.equals("UNLOCK")) {
                return 16;
            }
            qf6.j("No enum constant fi.iki.elonen.NanoHTTPD.Method.".concat(str));
            return 0;
        }
        scg.i("Name is null");
        return 0;
    }

    public static float[] a(xp6 xp6Var, long j) {
        int i;
        int i2;
        float[] fArr = new float[9];
        xp6Var.a().getValues(fArr);
        float[] fArr2 = new float[16];
        fArr2[10] = 1.0f;
        for (int i3 = 0; i3 < 3; i3++) {
            for (int i4 = 0; i4 < 3; i4++) {
                if (i3 == 2) {
                    i = 3;
                } else {
                    i = i3;
                }
                if (i4 == 2) {
                    i2 = 3;
                } else {
                    i2 = i4;
                }
                fArr2[(i << 2) + i2] = fArr[(i3 * 3) + i4];
            }
        }
        float[] fArr3 = new float[16];
        Matrix.transposeM(fArr3, 0, fArr2, 0);
        return fArr3;
    }

    public static void b(y57 y57Var, RectF rectF) {
        View menuLiftedView = y57Var.getMenuLiftedView();
        rectF.set(0.0f, 0.0f, menuLiftedView.getWidth(), menuLiftedView.getHeight());
    }

    public static int c(String str) {
        if (str == null) {
            return 0;
        }
        try {
            return C(str);
        } catch (IllegalArgumentException unused) {
            return 0;
        }
    }

    public static String d(int i) {
        switch (i) {
            case 1:
                return "Switching Protocols";
            case 2:
                return "OK";
            case 3:
                return "Created";
            case 4:
                return "Accepted";
            case 5:
                return "No Content";
            case 6:
                return "Partial Content";
            case 7:
                return "Multi-Status";
            case 8:
                return "Moved Permanently";
            case 9:
                return "Found";
            case 10:
                return "See Other";
            case 11:
                return "Not Modified";
            case 12:
                return "Temporary Redirect";
            case 13:
                return "Bad Request";
            case 14:
                return "Unauthorized";
            case 15:
                return "Forbidden";
            case 16:
                return "Not Found";
            case 17:
                return "Method Not Allowed";
            case 18:
                return "Not Acceptable";
            case 19:
                return "Request Timeout";
            case 20:
                return "Conflict";
            case 21:
                return "Gone";
            case 22:
                return "Length Required";
            case 23:
                return "Precondition Failed";
            case 24:
                return "Payload Too Large";
            case 25:
                return "Unsupported Media Type";
            case 26:
                return "Requested Range Not Satisfiable";
            case 27:
                return "Expectation Failed";
            case 28:
                return "Too Many Requests";
            case 29:
                return "Internal Server Error";
            case 30:
                return "Not Implemented";
            case 31:
                return "Service Unavailable";
            case 32:
                return "HTTP Version Not Supported";
            default:
                throw null;
        }
    }

    public static float e(float f, float f2, float f3, float f4) {
        return ((f * f2) / f3) + f4;
    }

    public static int f(float f, int i, int i2) {
        return Math.max(i2, pm.M(f) + i);
    }

    public static int g(int i, int i2, int i3, int i4) {
        return fl2.h(i) + i2 + i3 + i4;
    }

    public static int h(int i, int i2, int i3, ArrayList arrayList) {
        arrayList.add(Integer.valueOf(i));
        return i2 + i3;
    }

    public static int i(String str, String str2, SharedPreferences sharedPreferences, int i) {
        return sharedPreferences.getInt(str + str2, i);
    }

    public static bb9 j(View view, View view2, int i, int i2) {
        view.setLayoutParams(new dc9(i, i2));
        return new rc9(view2);
    }

    public static SharedPreferences.Editor k(SharedPreferences.Editor editor, String str, String str2, String str3, String str4) {
        return editor.remove(str).remove(str2).remove(str3).remove(str4);
    }

    public static ClassCastException l(Iterator it) {
        it.next().getClass();
        return new ClassCastException();
    }

    public static String m(long j, char c, StringBuilder sb) {
        sb.append(rf6.E(j, c));
        return sb.toString();
    }

    public static String n(long j, String str) {
        return str + j;
    }

    public static String o(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static String p(String str, String str2, String str3, String str4) {
        return str + str2 + str3 + str4;
    }

    public static String q(String str, String str2, String str3, StringBuilder sb) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        return sb.toString();
    }

    public static String r(StringBuilder sb, long j, String str) {
        sb.append(j);
        sb.append(str);
        return sb.toString();
    }

    public static ArrayList s(bm6 bm6Var, long j) {
        ArrayList arrayList = new ArrayList();
        bm6Var.k(j, arrayList);
        return arrayList;
    }

    public static ArrayList t(z77 z77Var) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(z77Var);
        return arrayList;
    }

    public static void u(MediaMetadataRetriever mediaMetadataRetriever) {
        if (mediaMetadataRetriever instanceof AutoCloseable) {
            mediaMetadataRetriever.close();
        } else if (!(mediaMetadataRetriever instanceof ExecutorService)) {
            if (qp8.B(mediaMetadataRetriever)) {
                mediaMetadataRetriever.release();
            } else {
                h58.d();
            }
        } else {
            throw null;
        }
    }

    public static void v(String str, String str2, int i, Object[] objArr, SpannableStringBuilder spannableStringBuilder) {
        spannableStringBuilder.append((CharSequence) pm.X2(rf6.a0(str, str2, i, objArr)));
    }

    public static void w(StringBuilder sb, char c, char c2, int i) {
        sb.append(c);
        sb.append(c2);
        sb.append(rf6.M0(i, null));
    }

    public static boolean x(fyb fybVar) {
        if (fybVar != null) {
            return true;
        }
        return false;
    }

    public static boolean y(String str, long j, SharedPreferences sharedPreferences, boolean z) {
        return sharedPreferences.getBoolean(str + j, z);
    }

    public static float z(float f, float f2, float f3, float f4) {
        return Math.max(f4, Math.min(f3, f / f2));
    }
}
