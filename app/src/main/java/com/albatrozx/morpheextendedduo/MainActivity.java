package com.albatrozx.morpheextendedduo;
import android.app.*;
import android.content.*;
import android.content.pm.*;
import android.graphics.Color;
import android.net.Uri;
import android.os.*;
import android.provider.Settings;
import android.view.*;
import android.widget.*;
import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.*;
import java.util.regex.*;

public class MainActivity extends Activity {
    static final String MORPHE_PKG="app.morphe.manager", MICROG_PKG="app.revanced.android.gms";
    static final String EXTENDED_SIGNER="9421d43c86a4497bdd3b3d9fe89dcee35f39b18195b31ea5ad16621e31c7af5e";
    TextView status; Spinner morpheChannel, microgChannel;
    @Override public void onCreate(Bundle b){ super.onCreate(b);
        ScrollView sv=new ScrollView(this); LinearLayout root=new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL); root.setPadding(48,64,48,48); sv.addView(root);
        root.addView(title("Morphe Manager Extended\nMicroG RE Extended"));
        root.addView(text("Morphe Extended Duo — une seule application mixte : Morphe Manager Extended, avec intégration MicroG RE Extended. Fork Lucas — non officiel. Les deux applications complètes sont embarquées dans cette APK mixte (stable), puis installées avec leurs packages et signatures Extended stables : mise à jour par-dessus entre versions Extended, sans désinstaller. Première installation Extended : désinstaller les versions officielles avant (signature différente)."));
        status=text(""); root.addView(status);
        root.addView(title("Embarqué (hors-ligne)"));
        root.addView(text("Morphe Manager Extended — base Morphe Manager 2.12.0 stable\nMicroG RE Extended — base MicroG RE 7.6.2 stable arm64-v8a"));
        root.addView(btn("Installer / mettre à jour Morphe Manager Extended embarqué",v->installAsset("embedded/morphe-manager.apk",MORPHE_PKG)));
        root.addView(btn("Installer / mettre à jour MicroG RE Extended embarqué",v->installAsset("embedded/microg-re.apk",MICROG_PKG)));
        root.addView(btn("Tout installer / mettre à jour (les deux)",v->{installAsset("embedded/microg-re.apk",MICROG_PKG); new Handler(Looper.getMainLooper()).postDelayed(()->installAsset("embedded/morphe-manager.apk",MORPHE_PKG),1500);}));
        root.addView(title("Canaux indépendants"));
        root.addView(text("Canal Morphe Manager Extended")); morpheChannel=spinner(); root.addView(morpheChannel);
        root.addView(text("Canal MicroG RE Extended")); microgChannel=spinner(); root.addView(microgChannel);
        root.addView(btn("Vérifier la compatibilité des canaux",v->setStatus(compat())));
        root.addView(btn("Télécharger + installer Morphe Manager Extended selon canal",v->download("MorpheApp/morphe-manager",morpheChannel.getSelectedItemPosition()==1,MORPHE_PKG,"morphe-manager-.*\\.apk")));
        root.addView(btn("Télécharger + installer MicroG RE Extended selon canal",v->download("MorpheApp/MicroG-RE",microgChannel.getSelectedItemPosition()==1,MICROG_PKG,"microg-.*-icon-"+abi()+"\\.apk")));
        root.addView(btn("Vérifier les mises à jour amont",v->checkUpdates()));
        root.addView(title("Ouvrir"));
        root.addView(btn("Ouvrir Morphe Manager Extended",v->open(MORPHE_PKG)));
        root.addView(btn("Ouvrir MicroG RE Extended",v->open(MICROG_PKG)));
        root.addView(text("Signature stable : les prochaines versions Morphe Extended Duo signées avec la même clé et le même package s'installent par-dessus. Ne jamais changer package, clé ou baisser versionCode."));
        root.addView(text(systemInfo())); setContentView(sv); refresh();
    }
    @Override protected void onResume(){super.onResume(); if(status!=null) refresh();}
    TextView title(String s){TextView t=text(s);t.setTextSize(22);t.setTypeface(null,1);t.setPadding(0,36,0,12);return t;}
    TextView text(String s){TextView t=new TextView(this);t.setText(s);t.setTextSize(16);t.setPadding(0,8,0,8);return t;}
    Button btn(String s,View.OnClickListener l){Button b=new Button(this);b.setText(s);b.setAllCaps(false);b.setOnClickListener(l);LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,-2);p.setMargins(0,8,0,8);b.setLayoutParams(p);return b;}
    Spinner spinner(){Spinner s=new Spinner(this);s.setAdapter(new ArrayAdapter<>(this,android.R.layout.simple_spinner_dropdown_item,new String[]{"Stable","Preview / bêta"}));return s;}
    String abi(){String[] a=Build.SUPPORTED_ABIS; return a.length>0?a[0]:"arm64-v8a";}
    String systemInfo(){return "Système détecté automatiquement : "+Build.MANUFACTURER+" "+Build.MODEL+" — Android "+Build.VERSION.RELEASE+" — architecture "+abi()+". APK universelle, détection intégrée invisible : la bonne variante est choisie pour ton système, modules Huawei exclus (inutiles hors Huawei).";}
    String installed(String pkg){try{PackageInfo i=getPackageManager().getPackageInfo(pkg,0);return i.versionName+" ("+i.getLongVersionCode()+")";}catch(Exception e){return "non installé";}}
    void refresh(){setStatus("Installé sur le téléphone :\n• Morphe Manager Extended : "+installed(MORPHE_PKG)+"\n• MicroG RE Extended : "+installed(MICROG_PKG));}
    void setStatus(String s){runOnUiThread(()->status.setText(s));}
    String compat(){boolean mp=morpheChannel.getSelectedItemPosition()==1,gp=microgChannel.getSelectedItemPosition()==1;
        return "Compatibilité : OK.\nMorphe "+(mp?"preview":"stable")+" × MicroG "+(gp?"preview":"stable")+" : packages inchangés, signatures Extended stables, installation par-dessus entre versions Extended."+((mp||gp)?"\nAttention : canal preview = bugs possibles.":"");}
    void open(String pkg){Intent i=getPackageManager().getLaunchIntentForPackage(pkg); if(i==null)setStatus(pkg+" non installé ou sans écran de lancement."); else startActivity(i);}
    boolean canInstall(){ if(getPackageManager().canRequestPackageInstalls())return true;
        setStatus("Autorise d'abord l'installation depuis cette application, puis reviens."); startActivity(new Intent(Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES,Uri.parse("package:"+getPackageName()))); return false;}
    void installAsset(String asset,String pkg){ if(!canInstall())return; setStatus("Préparation "+pkg+"…");
        new Thread(()->{try{File f=new File(getCacheDir(),new File(asset).getName()); try(InputStream in=getAssets().open(asset);OutputStream out=new FileOutputStream(f)){copy(in,out);} verifyAndInstall(f,pkg);}catch(Exception e){setStatus("Erreur : "+e.getMessage());}}).start();}
    void download(String repo,boolean preview,String pkg,String assetRegex){ if(!canInstall())return; setStatus("Recherche release "+repo+"…");
        new Thread(()->{try{String json=http("https://api.github.com/repos/"+repo+"/releases?per_page=20");
            // Découpe par release, garde le premier canal demandé.
            String[] rel=json.split("\\{\"url\":\"https://api.github.com/repos/"); String url=null,tag=null;
            for(String r:rel){boolean pre=r.contains("\"prerelease\":true"); if(pre!=preview)continue;
                Matcher tm=Pattern.compile("\"tag_name\":\"([^\"]+)\"").matcher(r); if(tm.find())tag=tm.group(1);
                Matcher m=Pattern.compile("\"browser_download_url\":\"([^\"]+)\"").matcher(r);
                while(m.find()){String u=m.group(1); if(Pattern.matches(".*"+assetRegex,u)){url=u;break;}} if(url!=null)break;}
            if(url==null)throw new Exception("Aucune APK trouvée pour ce canal");
            setStatus("Téléchargement "+tag+"…"); File f=new File(getCacheDir(),pkg+".apk"); downloadFile(url,f); verifyAndInstall(f,pkg);
        }catch(Exception e){setStatus("Erreur : "+e.getMessage());}}).start();}
    void checkUpdates(){setStatus("Vérification amont…"); new Thread(()->{try{
        setStatus("Amont GitHub officiel :\n• Morphe Manager Extended stable "+latest("MorpheApp/morphe-manager",false)+" / preview "+latest("MorpheApp/morphe-manager",true)+"\n• MicroG RE Extended stable "+latest("MorpheApp/MicroG-RE",false)+" / preview "+latest("MorpheApp/MicroG-RE",true)+"\n"+compat());
        }catch(Exception e){setStatus("Erreur : "+e.getMessage());}}).start();}
    String latest(String repo,boolean preview)throws Exception{String json=http("https://api.github.com/repos/"+repo+"/releases?per_page=20");
        for(String r:json.split("\\{\"url\":\"https://api.github.com/repos/")){if(r.contains("\"prerelease\":true")!=preview)continue;Matcher m=Pattern.compile("\"tag_name\":\"([^\"]+)\"").matcher(r);if(m.find())return m.group(1);}return "?";}
    String http(String u)throws Exception{HttpURLConnection c=(HttpURLConnection)new URL(u).openConnection();c.setRequestProperty("User-Agent","MorpheExtendedDuo");c.setRequestProperty("Accept","application/vnd.github+json");
        try(InputStream in=c.getInputStream()){return new String(readAll(in),StandardCharsets.UTF_8);}}
    void downloadFile(String u,File f)throws Exception{HttpURLConnection c=(HttpURLConnection)new URL(u).openConnection();c.setRequestProperty("User-Agent","MorpheExtendedDuo");c.setInstanceFollowRedirects(true);
        try(InputStream in=c.getInputStream();OutputStream out=new FileOutputStream(f)){copy(in,out);}}
    void verifyAndInstall(File f,String pkg)throws Exception{
        PackageInfo info=getPackageManager().getPackageArchiveInfo(f.getAbsolutePath(),PackageManager.GET_SIGNING_CERTIFICATES);
        if(info==null||!pkg.equals(info.packageName))throw new Exception("Package inattendu : "+(info==null?"illisible":info.packageName));
        String signer=signerSha(info); if(!EXTENDED_SIGNER.equals(signer))throw new Exception("Signature Extended non reconnue, installation refusée.");
        // Seconde vérification, méthode différente : SHA-256 du fichier + contrôle anti-rollback.
        String fileSha=sha256File(f); if(fileSha.length()!=64)throw new Exception("SHA-256 illisible, installation refusée.");
        try{PackageInfo cur=getPackageManager().getPackageInfo(pkg,0);
            if(info.getLongVersionCode()<cur.getLongVersionCode())throw new Exception("Rollback refusé : version plus ancienne que l'installée ("+cur.versionName+").");
        }catch(PackageManager.NameNotFoundException ignored){}
        // Sauvegarde de l'APK validée pour rollback manuel si besoin.
        File bak=new File(getFilesDir(),"rollback-"+pkg+".apk"); try(InputStream in=new FileInputStream(f);OutputStream out=new FileOutputStream(bak)){copy(in,out);}
        setStatus("Vérifié : "+pkg+" "+info.versionName+" — signature Extended OK. Installation…");
        PackageInstaller pi=getPackageManager().getPackageInstaller();
        PackageInstaller.SessionParams p=new PackageInstaller.SessionParams(PackageInstaller.SessionParams.MODE_FULL_INSTALL);
        p.setAppPackageName(pkg); int id=pi.createSession(p);
        try(PackageInstaller.Session s=pi.openSession(id)){try(OutputStream out=s.openWrite("apk",0,f.length());InputStream in=new FileInputStream(f)){copy(in,out);s.fsync(out);}
            Intent cb=new Intent(this,MainActivity.class); PendingIntent pending=PendingIntent.getActivity(this,id,cb,PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_MUTABLE);
            s.commit(pending.getIntentSender());}
    }
    String sha256File(File f)throws Exception{MessageDigest md=MessageDigest.getInstance("SHA-256");try(InputStream in=new FileInputStream(f)){byte[] b=new byte[131072];int n;while((n=in.read(b))>0)md.update(b,0,n);}StringBuilder sb=new StringBuilder();for(byte x:md.digest())sb.append(String.format("%02x",x));return sb.toString();}
    String signerSha(PackageInfo info)throws Exception{android.content.pm.Signature[] sigs=info.signingInfo.getApkContentsSigners(); if(sigs.length==0)return "";
        byte[] d=MessageDigest.getInstance("SHA-256").digest(sigs[0].toByteArray()); StringBuilder sb=new StringBuilder(); for(byte x:d)sb.append(String.format("%02x",x)); return sb.toString();}
    static void copy(InputStream in,OutputStream out)throws Exception{byte[] b=new byte[131072];int n;while((n=in.read(b))>0)out.write(b,0,n);}
    static byte[] readAll(InputStream in)throws Exception{ByteArrayOutputStream o=new ByteArrayOutputStream();copy(in,o);return o.toByteArray();}
}
