package sn.edu.isepat.tic.dbe.p6.GestionEtudiant.init;

public class DataUtils {

     static String[] nomsSenegalais = {
            "Diop", "Ndiaye", "Fall", "Ndiaye", "Sarr", "Ba", "Diallo", "Gueye", "Seck", "Faye",
            "Sow", "Sy", "Thiam", "Cisse", "Camara", "Ndao", "Niang", "Dieng", "Kane", "Ndour",
            "Mbaye", "Sagna", "Toure", "Barry", "Balde", "Keita", "Traore", "Konate", "Coulibaly", "Dembele",
            "Dia", "Ndoye", "Gomis", "Leye", "Seye", "Diagne", "Samb", "Beye", "Loum", "Coly",
            "Sané", "Mané", "Fofana", "Drame", "Gning", "Ndong", "Wade", "Fallou", "Thioye", "Khouma",
            "Guirassy", "Ndaw", "Sarré", "Bousso", "Ndoye", "Kebe", "Niane", "Sakho", "Daff", "Ndoye",
            "Ngom", "Mbengue", "Faty", "Diatta", "Badji", "Sonko", "Sadio", "Goudiaby", "Diouf", "Thior",
            "Ndir", "Sambou", "Diatta", "Ndour", "Cissokho", "Faye", "Mbodj", "Ndoye", "Deme", "Gaye",
            "Ndiouga", "Ndour", "Seye", "Fall", "Ba", "Ndao", "Ndiaye", "Sarr", "Gueye", "Sy",
            "Diallo", "Seck", "Faye", "Sow", "Thiam", "Cisse", "Camara", "Niang", "Dieng", "Kane"
    };

    static String[] nomsAfricains = {
            "Adeyemi", "Okafor", "Nwankwo", "Balogun", "Adebayo", "Ogunleye", "Olawale", "Chukwu", "Eze", "Ibrahim",
            "Mensah", "Owusu", "Boateng", "Appiah", "Asante", "Osei", "Addo", "Baah", "Nyarko", "Amankwah",
            "Abebe", "Tesfaye", "Bekele", "Tadesse", "Gebre", "Haile", "Kebede", "Alemu", "Worku", "Mekonnen",
            "Mugabe", "Ncube", "Dlamini", "Nkosi", "Zulu", "Moyo", "Khumalo", "Sibanda", "Ndlovu", "Mthembu",
            "Mwangi", "Otieno", "Omondi", "Kamau", "Wanjiru", "Kariuki", "Njoroge", "Mutua", "Ndungu", "Kipchoge",
            "Banda", "Phiri", "Tembo", "Zulu", "Chirwa", "Mbewe", "Kalua", "Ngwira", "Kaponda", "Zimba",
            "Makinde", "Ajayi", "Olatunji", "Adesina", "Ogundele", "Oyelowo", "Akinwale", "Ojo", "Lawal", "Sule",
            "El-Sayed", "Hassan", "Mahmoud", "Abdallah", "Farouk", "Nasser", "Khalil", "Youssef", "Karim", "Fahmy",
            "Biko", "Mandela", "Sisulu", "Tutu", "Mbeki", "Ramaphosa", "Zuma", "Motsepe", "Lekota", "Malema",
            "Traore", "Coulibaly", "Konate", "Keita", "Diallo", "Camara", "Barry", "Sow", "Bah", "Doumbia"
    };


    static String[] prenomsGarcons = {
            "Mamadou", "Ibrahima", "Ousmane", "Cheikh", "Amadou", "Abdoulaye", "Moussa", "Aliou", "Serigne", "Babacar",
            "Modou", "Pape", "Elhadji", "Lamine", "Boubacar", "Souleymane", "Seydou", "Daouda", "Mor", "Thierno",
            "Issa", "Oumar", "Adama", "Samba", "Moustapha", "Malick", "Alpha", "Bara", "Landing", "Ansoumana",
            "Djiby", "Fodé", "Amath", "Pathé", "Yaya", "Saliou", "Cheikhouna", "Abdou", "Mory", "Ibra",
            "Tidiane", "Ousseynou", "Mouhamed", "Khady", "Fallou", "Penda", "Sidy", "Lassana", "Mamadouba", "Khadim",
            "Babou", "Baye", "Ibrahima Khalil", "Abdou Karim", "Mamadou Lamine", "Omar", "Amine", "Karim", "Bilal", "Younes",
            "Hassan", "Hussein", "Hamza", "Zakaria", "Rachid", "Nabil", "Samir", "Walid", "Anas", "Yassine",
            "Soufiane", "Mehdi", "Tarik", "Imad", "Othmane", "Fares", "Ayoub", "Zinedine", "Hakim", "Noureddine",
            "Khalifa", "Cheikh Tidiane", "Serigne Fallou", "Mame", "Elimane", "Gora", "Demba", "Bassirou", "Birame", "Alassane",
            "Mouhamadou", "Ababacar", "Mamadou Moustapha", "Cheikh Ahmadou", "Serigne Touba", "Abdou Rahmane", "Ousmane Sarr", "Alioune", "Abdou Aziz", "Mamadou Ndiaye"
    };


    static String[] prenomsAfricains = {
            "Ade", "Adebayo", "Adekunle", "Adisa", "Ademola", "Adetokunbo", "Afolabi", "Akin", "Akinwale", "Akinyemi",
            "Babajide", "Babajimi", "Babatunde", "Bankole", "Bolaji", "Chibuzo", "Chidi", "Chidubem", "Chika", "Chinedu",
            "Chinonso", "Chukwuemeka", "Chukwudi", "Chukwuka", "Chuma", "Ebuka", "Emeka", "Eze", "Ezequiel", "Ifeanyi",
            "Ikenna", "Ibrahim", "Idris", "Isa", "Ismaila", "Jelani", "Juma", "Kabelo", "Kagiso", "Kamogelo",
            "Karabo", "Katlego", "Kelechi", "Kgosi", "Kofi", "Kwabena", "Kwame", "Kwasi", "Lethabo", "Lesedi",
            "Lindani", "Lunga", "Malik", "Mandisa", "Mandla", "Mpho", "Musa", "Nabil", "Nasser", "Neo",
            "Nkosi", "Nnamdi", "Obinna", "Oghene", "Okechukwu", "Olumide", "Oluwaseun", "Oluwafemi", "Opeyemi", "Osaze",
            "Sabelo", "Sandile", "Sibusiso", "Sipho", "Solomon", "Tariq", "Tau", "Teboho", "Temidayo", "Thabo",
            "Themba", "Thulani", "Tinashe", "Tonderai", "Tshepo", "Tumelo", "Uche", "Umar", "Yared", "Yonas",
            "Yohannes", "Zanele", "Zuberi", "Zwelakhe", "Abdulahi", "Faraji", "Hassan", "Baraka", "Salim", "Rashid"
    };

    static  String[] NOMS_FILLES_AFRICAINES = {
            "Adeyemi", "Okafor", "Nwankwo", "Balogun", "Adebayo", "Ogunleye", "Olawale", "Chukwu", "Eze", "Ibrahim",
            "Mensah", "Owusu", "Boateng", "Appiah", "Asante", "Osei", "Addo", "Baah", "Nyarko", "Amankwah",
            "Abebe", "Tesfaye", "Bekele", "Tadesse", "Gebre", "Haile", "Kebede", "Alemu", "Worku", "Mekonnen",
            "Mugabe", "Ncube", "Dlamini", "Nkosi", "Zulu", "Moyo", "Khumalo", "Sibanda", "Ndlovu", "Mthembu",
            "Mwangi", "Otieno", "Omondi", "Kamau", "Wanjiru", "Kariuki", "Njoroge", "Mutua", "Ndungu", "Kipchoge",
            "Banda", "Phiri", "Tembo", "Chirwa", "Mbewe", "Kalua", "Ngwira", "Kaponda", "Zimba", "Kunda",
            "Makinde", "Ajayi", "Olatunji", "Adesina", "Ogundele", "Oyelowo", "Akinwale", "Ojo", "Lawal", "Sule",
            "El-Sayed", "Hassan", "Mahmoud", "Abdallah", "Farouk", "Nasser", "Khalil", "Youssef", "Karim", "Fahmy",
            "Biko", "Mandela", "Sisulu", "Tutu", "Mbeki", "Ramaphosa", "Zuma", "Motsepe", "Lekota", "Malema",
            "Traore", "Coulibaly", "Konate", "Keita", "Doumbia", "Fofana", "Sidibe", "Sissoko", "Kone", "Sangare"
    };


    static String[] NOMS_FILLES_SN = {
            "Diop", "Ndiaye", "Fall", "Sarr", "Ba", "Diallo", "Gueye", "Seck", "Faye", "Sow",
            "Sy", "Thiam", "Cisse", "Camara", "Ndao", "Niang", "Dieng", "Kane", "Ndour", "Mbaye",
            "Sagna", "Toure", "Barry", "Balde", "Keita", "Traore", "Konate", "Coulibaly", "Dembele", "Dia",
            "Ndoye", "Gomis", "Leye", "Seye", "Diagne", "Samb", "Beye", "Loum", "Coly", "Sané",
            "Mané", "Fofana", "Drame", "Gning", "Ndong", "Wade", "Thioye", "Khouma", "Guirassy", "Ndaw",
            "Sarré", "Bousso", "Kebe", "Niane", "Sakho", "Daff", "Ngom", "Mbengue", "Faty", "Diatta",
            "Badji", "Sonko", "Goudiaby", "Diouf", "Thior", "Ndir", "Sambou", "Cissokho", "Mbodj", "Deme",
            "Gaye", "Ndiouga", "Ndour", "Seye", "Fall", "Ba", "Ndao", "Ndiaye", "Sarr", "Gueye",
            "Sy", "Diallo", "Seck", "Faye", "Sow", "Thiam", "Cisse", "Camara", "Niang", "Dieng",
            "Kane", "Diop", "Ndoye", "Mbaye", "Sagna", "Toure", "Barry", "Balde", "Keita", "Traore"
    };
}
