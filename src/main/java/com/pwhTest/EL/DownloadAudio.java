package com.pwhTest.EL;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;

import org.json.JSONObject;
 
public class DownloadAudio {
	
	
	public static void save(String word,String audioUrl,String savePath ) {

        
        try {
            URL url = new URL(audioUrl);
            HttpsURLConnection connection = (HttpsURLConnection) url.openConnection();
            connection.setRequestMethod("GET");

            try (InputStream inputStream = connection.getInputStream();
                 OutputStream outputStream = new FileOutputStream(savePath)) {
                byte[] buffer = new byte[4096];
                int bytesRead;
                while ((bytesRead = inputStream.read(buffer)) != -1) {
                    outputStream.write(buffer, 0, bytesRead);
                }
                outputStream.flush(); // 确保所有数据都被写出
            }
            System.out.println("音频下载并保存成功:"+word);
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("下载音频时发生错误:"+word);
        }		
	}
	
	
	public static void downloadAudios(){
      String audioBaseUrl = "https://dict.youdao.com/dictvoice?audio="; // 替换为实际的音频URL
      String saveBasePath = AssembleTrain.PROJECT_PATH+"\\WordAudioStock2"; // 指定保存路径和文件名
		
      File folder = new File(saveBasePath);
      File[] listOfFiles = folder.listFiles();

      Set<String> exists=new HashSet<String>();

      for (File file : listOfFiles) {
      	if(file.getName().endsWith(".mp3")) {
      		exists.add(file.getName().replaceAll(".mp3", ""));
      	}
      }
      
      
      
		HttpsURLConnection.setDefaultHostnameVerifier(new HostnameVerifier() {
		    public boolean verify(String hostname, SSLSession session) {
		        return true; // 总是返回 true，不进行主机名验证
		    }
		});

		String[] wordArr=new String[] {
				"pope","prevailing","seaport","pertinence","flicker","mince","milkman","kangaroo","Occident","wreck","imperfect","dishonor","counsellor","oscillation","ultimo","needful","everlasting","appendix","notably","snobbery","mass media","baker","ailment","overload","capitalize","acrobatics","cooperative","snore","willow","Moslem","orchard","papercutting","Islam","Boxing Day","clutch","heartfelt","retroactive","protracted","agreeably","rejoice","inefficient","better-off","prudence","stow","playmate","vengeance","financier","pore","sonnet","daze","conscientiously","Frenchman","ambient","subsequently","craftsmanship","eloquent","pier","insolvent","crumb","economically","stirring","boldness","fervent","sleet","deceitful","rescind","contractual","slay","unsalable","kernel","dreary","mathematician","distributor","textual","disdain","ramble","oppression","foliage","impartial","overjoy","upside","desperation","robber","vainly","pulley","stronghold","slap","malaise","reimburse","deliverance","concurrence","saddle","foreman","referent","romanticism","faithful","Jewish","sheepish","bottle-neck","provocation","passable","delinquent","fitness","incorporated","middleman","myriad","Brazil","inflammable","serpent","kindle","polarity","bourgeois","justifiable","par","accede","deform","businesslike","triplicate","nightgown","shoemaker","nestle","typewriter","nullify","divergence","transact","derrick","middling","catalyst","skyrocket","vowel","ballooning","crooked","panther","lasting","nourishment","Saturn","outermost","absent-minded","semiconductor","downwards","protectionism","perturbed","competitiveness","indebtedness","monarch","flannel","deathly","post-office","elliptical","antonymous","enumerate","tonne","hare","effectiveness","chiefly","hurrah","namesake","weld","vouch","haggard","mariner","figurative","ulcer","inconsistency","wade","motorist","sickle","porcelain","observance","popcorn","immortal","resentful","cutter","marketable","wrist","dummy","mule","burdensome","shopkeeper","faultless","greengrocer","Egyptian","frock","secretariat","utterance","sneer","modulate","embroider","litre","computerization","destine","yeast","angular","leopard","enrolment","remit","hedgehog","pertinent","fiddle","razor","wholesaler","pictorial","supersonic","penicillin","queer","hijacker","United States","drench","booklet","stagger","labor-intensive","slowdown","pneumatic","frankly","gramophone","conjunction","arrear","note-taking","assertion","neutrality","shorts","debit","hitherto","handkerchief","obstinate","mechanically","quilt","thoroughly","lump sum","desolation","tomb","grasshopper","pyjamas","quay","dispel","reclaim","meditate","inconsistent","bushel","denounce","slit","sham","awfully","impractical","fishery","manifesto","moan","pertain","kilowatt","remoteness","quench","adverbial","frugal","overcast","duke","displeasure","steward","conduce","sardine","governess","earthly","detract","Arabic","optimize","contemptuous","etc","bridle","reap","delinquency","pitcher","streetcar","bristle","sneak","comparison","swan","heroic","restock","applicable","revert","outlandish","alas","traverse","creditworthy","nightingale","get-together","ginger","continuance","amplifier","denominate","indent","rod","chatter","canned","motorcar","muse","accidentally","levy","oblong","grunt","cleverness","mishandle","twentieth","headlong","proforma","promissory","Ireland","flux","redeem","remuneration","skull","conformity","pilferage","wounded","frontier","wring","endeavor","conceptive","quartz","metallurgy","prelude","irresistible","distinguished","Antarctic","sprain","pebble","delusive","filth","plunder","resolutely","lining","distributorship","earmark","punctuation","Mexico","skirmish","equilibrium","ply","capita","lame","talkative","moderately","glisten","farmhand","intimation","implore","wherein","exalted","radial","lessen","crook","construe","remittance","jumble","testify","undue","sneaker","reef","inefficiency","waver","warship","nail","dung","reed","pigment","herewith","cartridge","off-grade","immoral","auspice","subjunctive","ajar","waterfront","triangular","cordially","dissipate","hereinafter","scorch","flask","mattress","bearish","mosque","hymn","awkwardness","realist","colonist","woodpecker","aluminum","incompatible","limousine","Scottish","celery","diction","stillness","backbone","indemnify","mournful","ferryboat","magician","lark","inclination","shear","slumber","defray","Arabian","forbidden","holder","plenary","Swede","haughty","clientele","first-rate","perusal","extensively","rapture","speculator","pluck","coincident","Jew","serene","countenance","antecedent","navigable","sterling","shovel","lifetime","voting","amends","reiterate","neutron","del credere","bias","jettison","stencil","layday","clatter","impost","﻿english","insufficient","Xerox","phonetics","arbitration","ampere","Irish","surmise","exaggerated","eradicate","winding","crossroads","embarrassing","aching","redound","ballroom","check-out","thunderstorm","foodstuff","disgustful","rattle","scotch","polymer","gymnast","Italian","pursuance","plural","unlawful","whisker","indigestion","thicken","intrude","brute","booming","typist","Scotsman","prudent","thrash","enclose","pail","unjust","undermentioned","aural","transshipment","stylist","grey","hydroelectric","endorse","inasmuch","marvel","droop","Danish","Mercury","pricing","inundate","microprocessor","plump","encircle","plume","Greece","nostril","explanatory","plumb","hatred","deformation","savings","severely","hey","torpedo","treason","pedal","fire-engine","inlet","hardness","lapse","omen","paper-cut","latent","Leninism","refined","flake","tape-recording","muffle","explicitly","bomber","make-up","back-call","glorify","Swiss","pressing","appreciably","crimson","baroness","congressman","pantry","financing","growl","pane","immaterial","crutch","mischief","off-duty","fury","murmur","baggy","United Kingdom","leeway","frying-pan","disgrace","continuously","appreciable","postulate","ravage","acrobat","northward","idleness","grove","glassware","incredulous","circumference","chap","inversely","hull","preside","persevere","icebound","amicable","nun","outlay","aviation","wrapper","constantly","ruinous","precedence","flatten","mustard","squash","playwright","unsuitable","bumpy","shun","sinful","jewelry","marked","turbine","hysteric","marketplace","repute","amiable","inwards","Protestant","fumble","persuasion","zipcode","macroeconomics","loudspeaker","producer","expedience","skate","matinee","wagon","reactor","volley","awaken","fortuity","muffler","en route","footing","space shuttle","radiant","jot","comedian","declining","mumble","malady","clown","scorching","frighten","uphold","rinse","gale","sprout","actuality","viscous","rebate","hereafter","left-handed","bewilder","barter","workmanship","teapot","prosecutor","kerosene","prairie","ellipsis","linguist","disinclined","puppet","marking","confession","variance","valued","posterity","Denmark","earl","rake","abrogation","incoterms","siren","contracted","radioactive","butchery","underline","overextend","fig","fiery","hoarse","conversely","den","meek","fir","Swedish","canon","blacksmith","tramp","traitor","hush","trim","foregoing","principally","reimbursement","illusive","overcharge","memoir","sofa","gang","tuberculosis","disclaim","ordinarily","proceeding","fleshy","peninsular","Arab","subsidiary","shrine","firework","entreat","boiling","cuckoo","puppy","outland","turning","simultaneously","Atlantic","replenish","hoe","influential","radish","GNP","dainty","abasement","pickle","recourse","disparity","experimentation","exoneration","conduction","consignment","relinquish","permanence","tombstone","keeping","reverence","piston","shutter","quicken","chestnut","jingle","requisite","sunflower","flu","inaugural","incompatibility","grumble","enchant","counter-offer","supersede","voter","Arctic","unfit","jug","masterpiece","goodwill","radium","rigor","furnace","haunt","thickness","scarf","inconvenient","residual","therewith","recompense","fore","woe","dramatize","disillusion","armour","shipwreck","hydraulic","Rome","limestone","unworkable","undersigned","airliner","radius","hundredth","telex","fortitude","perturb","vault","baron","CIF","proprietorship","fractional","thereafter","sermon","hideous","upside-down","affirm","dike","sculptor","thereof","temptation","pretentious","fob","pawn","Turk","distract","countersign","locust","abeyance","lathe","aggregation","demurrage","thereon","packing","twilight","candid","trot","ferry","color-blind","rock-bottom","proprietor","applaud","Mexican","stevedore","lumber","ecstasy","deposition","priest","specification","screwdriver","tyrant","childlike","Fahrenheit","wreath","complimentary","subsequence","arrogantly","pious","keyhole","unconditionally","adjoin","cavern","arduous","fort","adverb","tabulate","congress","therein","misgiving","memo","superficial","opium","carol","distillation","exasperate","bitterness","fathom","contemplate","rheumatism","stadium","demolition","highland","zinc","burnt","prism","faithfully","bookshelf","feudalism","torrent","salable","frail","doorway","cheeky","inorganic","fodder","blockage","exclusivity","economize","deflect","stereo","thumbtack","brittle","sieve","mitten","discreetly","ferrous","rascal","bacterium","accrue","signpost","indefinitely","occurrence","diver","induction","composed","windowsill","tare","hereto","grudge","hairdress","brim","condenser","fanatic","lengthen","thorn","halve","bent","smack","subdue","expressly","Roman","sullen","deceit","lantern","maize","fowl","dictatorship","dungeon","soot","oceanography","le","discreet","disburse","erasure","presumably","eyelid","consonant","practically","pursuant","engulf","cassette","astound","sift","brotherhood","platinum","diverge","therefrom","insofar","countersignature","wavelength","brook","peripheral","whaling","syllable","daybreak","poker","windmill","definitive","cheating","paralyse","millimetre","puff","dramatist","perimeter","tactics","dispose","disc","sore","thermometer","reportage","codify","importer","strife","furrow","Canadian","abundance","transformer","seam","past-due","salability","dialog","sultry","overpayment","roundabout","mesh","repeal","zebra","gorilla","rooster","rebuke","constable","exonerate","rotary","bread-earner","masculine","fright","disbursement","walnut","Mediterranean","contingency","opal","cock","telefax","Paris","villa","epoch-making","curl","profess","deceased","splendid","miscarry","componential","registered","vase","decency","expedient","unaccommodating","Marxism","supposing","baby-sit","multifunction","theatre","scarlet","unduly","inevitably","dependant","Brazilian","check-up","refinement","bookcase","trample","expiry","transship","choke","devaluation","dependability","subtract","herein","surveyor","haircut","allied","dissimilar","labor","pointed","miller","mystic","gratis","concur","mackintosh","serenity","bamboo shoot","hind","fret","uproar","fell","exporter","bookstore","mermaid","arbitrator","attentively","freshen","twinkle","righteous","transverse","eccentricity","lighter","heed","adorn","ballpoint pen","stab","glut","backwardness","stagnation","dealer","acquaint","peacock","Australia","sexuality","craftsman","thoughtless","dingy","haphazard","consign","arena","Iceland","lateral","melancholy","meticulously","motorcycle","hinterland","Portuguese","uniformly","engrave","lick","adhesive","bazaar","abrogate","farmhouse","sidewalk","richness","dumping","murderer","purchaser","dismal","lobster","reasonably","nausea","assassinator","flavor","cavalry","procurement","coefficient","converse","Latin","disadvantageous","mumps","forefather","engraving","gulp","saucer","rough","squat","behindhand","mast","decompose","yoke","revoke","prophesy","infantry","willingly","canvass","alcoholism","twig","outturn","disposed","sneeze","immature","shriek","bona fide","canary","airmail","ore","stew","bandit","fleece","gratifying","hotelling","groundless","baby-sitter","shapeless","deflection","pedlar","constitutive","disloyal","lattice","averagely","ditto","hereof","turnip","acknowledgment","surcharge","expedite","heiress","mob","intonation","electrify","torment","hitchhike","prefix","comparatively","binding","cone","tie-up","prick","hiss","occidental","repudiate","premises","typhoon","photostatic","opportune","mishap","provisional","moonlighting","leftover","lending","ominous","briefly","bonded","peasantry","yolk","shilling","countermand","filing","forefinger","axial","bossy","proletarian","novelette","propellent","breakage","conversant","fussy","boarding","itemize","mincer","seize","magnetism","slander","preset","shroud","gem","sheriff","discontinue","disallow","confess","Jesus","exasperation","federal","bygone","repent","bullish","inhabit","countermeasure","backdate","gratify","haste","stink","gutter","monastery","firmness","hairpin","hold-up","reconnaissance","blot","impurity","hindrance","preferably","tradesman","transferable","ineffectiveness","negligent","substantiate","armchair","olive","associative","Spanish","homogenous","gambler","hanger","dagger","feud","bitterly","parlor","vex","likeness","brace","peruse","rhyme","short-weight","fortress","fission","dazzling","permissive","rectangle","bosom","aforesaid","ferocious","ashtray","abridge","adornment","outright","bestow","eel","differential","Oceania","quart","forsake","holding","pneumonia","Negro","hearth","makeshift","cubism","accompaniment","scaly","axle","procure","shrill","agonize","chairwoman","unconscious","inverse","heartily","stowage","toad","deafen","demolish","ineffective","abortive","swarm","granite","garrison","quietness","assured","derivation","bullion","invoice","tally","standstill","underwriter","misinterpret","gust"
		};
		int i1=1;
		for(String e:wordArr) {
			System.out.println(i1+"/"+wordArr.length);
			if(exists.contains(e)) {
				i1++;
				continue;
			}else {
				save(e,audioBaseUrl+e+"&type=1",saveBasePath+"\\"+e+".mp3");
				exists.add(e);
				i1++;
			}

			
			try {
				Thread.sleep(2000);
			} catch (InterruptedException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
		}	
	}
	
	
	
	public static void findNoExistWords() {
//		
        File folder = new File("F:\\useful\\workspace\\word-listening-correction\\WordAudioStock");
        File[] listOfFiles = folder.listFiles();

        Set<String> exists=new HashSet<String>();

        for (File file : listOfFiles) {
        	if(file.getName().endsWith(".mp3")) {
        		exists.add(file.getName().replaceAll(".mp3", ""));
        	}
        }
        
        Set<String> exists2=new HashSet<String>();
        File folder2 = new File("F:\\useful\\workspace\\word-listening-correction\\IELES_WORD");
        listOfFiles = folder2.listFiles();
        int index=0;
        for (File file : listOfFiles) {
        	if(file.getName().endsWith(".csv")) {
		        try {
		            Scanner scanner = new Scanner(file,"UTF-8");
		 
		            while (scanner.hasNextLine()) {
		                String line = scanner.nextLine();
		                String[] values = line.split(",");
	                	if(index==0) {
	                		
	                	}else {
	                		if(values.length>=2) {
	                			String en=values[0].replaceAll("\"", "");
	                			exists2.add(en);
	                		}
	                	}
		                index++;
		            }
		 
		            scanner.close();
		        } catch (FileNotFoundException e1) {
		            e1.printStackTrace();
		        }
        	}
        }
        
        
        for(String e:exists2) {
        	if(!exists.contains(e)) {
        		System.out.print("\""+e+"\",");
        	}
        }
        

        
    }

	
	
    public static void main(String[] args) {
    	//    	findNoExistWords();
    	downloadAudios();
    }
    
}