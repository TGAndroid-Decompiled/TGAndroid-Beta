package defpackage;

import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import javax.net.SocketFactory;
public final class wxa {
    public final SocketFactory a;
    public final sa b;
    public final short c;
    public final int d;
    public final short e;

    public wxa(SocketFactory socketFactory, sa saVar, int i, int i2, int i3) {
        this.a = socketFactory;
        this.b = saVar;
        this.c = i;
        this.d = i2;
        this.e = i3;
    }

    public final Socket a(InetAddress[] inetAddressArr) {
        int i = 0;
        zzf zzfVar = new zzf((byte) 17, false);
        ArrayList arrayList = new ArrayList(inetAddressArr.length);
        ne neVar = null;
        short s = 0;
        for (InetAddress inetAddress : inetAddressArr) {
            int i2 = this.d;
            if ((i2 != 2 || (inetAddress instanceof Inet4Address)) && (i2 != 3 || (inetAddress instanceof Inet6Address))) {
                int i3 = s + this.e;
                ne neVar2 = new ne(i3, (byte) 16);
                arrayList.add(new vxa(zzfVar, this.a, new InetSocketAddress(inetAddress, this.b.b), this.c, neVar, neVar2));
                neVar = neVar2;
                s = i3;
            }
        }
        zzfVar.c = arrayList;
        zzfVar.b = new CountDownLatch(((ArrayList) zzfVar.c).size());
        ArrayList arrayList2 = (ArrayList) zzfVar.c;
        int size = arrayList2.size();
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            ((vxa) obj).start();
        }
        ((CountDownLatch) zzfVar.b).await();
        Socket socket = (Socket) zzfVar.d;
        if (socket != null) {
            return socket;
        }
        Exception exc = (Exception) zzfVar.e;
        if (exc != null) {
            throw exc;
        }
        throw new f0g(44, "No viable interface to connect");
    }
}
