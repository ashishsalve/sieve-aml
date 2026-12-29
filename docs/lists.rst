Watchlist Ingestion
===================

Fetch, parse, normalize, and index sanctions, debarment, wanted and politically exposed person
lists from their official publishers.

Supported Lists
---------------

The names, publishers and formats come from ``SourceCatalog``, the loader classes from
``ProviderRegistry.defaults()``. Both are in ``sieve-ingest`` and list every source Sieve can
load. The loader classes are in packages under ``dev.sieve.ingest``.

.. csv-table::
   :header: "List", "Publisher", "Format", "Loader class"
   :widths: 30 35 8 27

   "OFAC SDN", "U.S. Treasury, Office of Foreign Assets Control", "XML", "``ofac.OfacSdnProvider``"
   "OFAC Non-SDN", "U.S. Treasury, Office of Foreign Assets Control", "XML", "``ofac.OfacNonSdnProvider``"
   "US Trade CSL", "U.S. International Trade Administration", "JSON", "``ustrade.UsTradeCslProvider``"
   "US BIS Entity List", "U.S. Department of Commerce, Bureau of Industry and Security", "JSON", "``ustrade.BisEntityListProvider``"
   "US BIS MEU", "U.S. Department of Commerce, Bureau of Industry and Security", "JSON", "``ustrade.BisMilitaryEndUserProvider``"
   "EU Consolidated", "European Commission", "XML", "``eu.EuConsolidatedProvider``"
   "EU Sanctions Map", "European Union, EU Sanctions Map", "JSON", "``eu.EuSanctionsMapProvider``"
   "EU Travel Bans", "European Commission", "XML", "``eu.EuTravelBansProvider``"
   "EU Journal", "Official Journal of the European Union", "XML", "``eu.EuJournalProvider``"
   "UN Consolidated", "United Nations Security Council", "XML", "``un.UnConsolidatedProvider``"
   "UK HMT", "Foreign, Commonwealth and Development Office", "XML", "``uk.UkHmtProvider``"
   "Canada Consolidated", "Global Affairs Canada", "XML", "``ca.CanadaConsolidatedProvider``"
   "CH SECO", "State Secretariat for Economic Affairs (SECO)", "XML", "``ch.ChSecoProvider``"
   "AU DFAT", "Department of Foreign Affairs and Trade", "XLSX", "``au.AuDfatProvider``"
   "FR Trésor", "Direction générale du Trésor", "JSON", "``fr.FrTresorProvider``"
   "BE FOD", "FPS Finance (FOD Financiën)", "CSV", "``be.BeFodProvider``"
   "NZ Russia", "Ministry of Foreign Affairs and Trade", "XLSX", "``nz.NzRussiaProvider``"
   "JP MoF", "Ministry of Finance", "XLSX", "``jp.JpMofProvider``"
   "TR MASAK", "Financial Crimes Investigation Board (MASAK)", "XLSX", "``tr.TrMasakProvider``"
   "PL MSWiA", "Ministry of the Interior and Administration (MSWiA)", "HTML", "``pl.PlMswiaProvider``"
   "IL WMD/Terror", "National Bureau for Counter Terror Financing (NBCTF)", "XLSX", "``il.IlWmdTerrorProvider``"
   "MD Terror", "Intelligence and Security Service (SIS)", "HTML", "``md.MdTerrorProvider``"
   "MC Fund Freezing", "Government of Monaco", "JSON", "``mc.McFundFreezingProvider``"
   "UA NSDC", "National Security and Defense Council (NSDC)", "JSON", "``ua.UaNsdcProvider``"
   "QA NCTC", "National Counter Terrorism Committee (NCTC)", "JSON", "``qa.QaNctcProvider``"
   "ZA FIC", "Financial Intelligence Centre (FIC)", "XML", "``za.ZaFicProvider``"
   "LV FIU", "Financial Intelligence Unit (FID)", "XML", "``lv.LvFiuProvider``"
   "AR RePET", "Ministry of Justice (RePET)", "JSON", "``ar.ArRepetProvider``"
   "IN MHA", "Ministry of Home Affairs", "HTML", "``in.InMhaProvider``"
   "IN MHA Organisations", "Ministry of Home Affairs", "PDF", "``in.InMhaOrgProvider``"
   "US FBI Wanted", "U.S. Federal Bureau of Investigation", "JSON", "``usfbi.FbiWantedProvider``"
   "EU Most Wanted", "Europol (ENFAST)", "HTML", "``europol.EuMostWantedProvider``"
   "World Bank Debarred", "World Bank Group", "JSON", "``worldbank.WorldBankDebarredProvider``"
   "Wikidata PEPs", "Wikidata", "JSON", "``wikidata.WikidataPepProvider``"
   "GLEIF State-Owned", "Global Legal Entity Identifier Foundation", "JSON", "``gleif.GleifStateOwnedProvider``"
   "GLEIF Sanction-Linked", "Global Legal Entity Identifier Foundation", "JSON", "``gleif.GleifSanctionLinkedProvider``"
   "US HHS-OIG LEIE", "U.S. Department of Health and Human Services, Office of Inspector General", "CSV", "``ushhs.HhsOigLeieProvider``"
   "TW SHTC", "International Trade Administration, Ministry of Economic Affairs", "CSV", "``tw.TwShtcProvider``"
   "CA Listed Terrorists", "Public Safety Canada", "XML", "``ca.CaListedTerroristsProvider``"
   "NL Terrorism List", "Ministry of Foreign Affairs of the Netherlands", "ODS", "``nl.NlTerrorismProvider``"
   "SA PCCT", "Presidency of State Security of Saudi Arabia", "XLSX", "``sa.SaPcctProvider``"
   "IQ AML", "Anti-Money Laundering and Counter-Terrorism Financing Office of Iraq", "JSON", "``iq.IqAmlProvider``"
   "LT Entry Bans", "Migration Department of Lithuania", "JSON", "``lt.LtEntryBanProvider``"
   "BR Slave Labour Register", "Ministry of Labour and Employment of Brazil", "CSV", "``br.BrSlaveLabourProvider``"
   "IL NBCTF Crypto Seizures", "National Bureau for Counter Terror Financing (NBCTF)", "JSON", "``il.IlCryptoSeizureProvider``"
   "UK PSC Sanction-Linked", "Companies House", "JSON", "``ukpsc.UkPscLinkedProvider``"
   "PL GIIF Restrictive Measures", "General Inspector of Financial Information (GIIF), Ministry of Finance", "XLSX", "``pl.PlGiifProvider``"
   "UK Proscribed Organisations", "Home Office", "XML", "``uk.UkProscribedProvider``"
   "AU Listed Terrorist Organisations", "Department of Home Affairs", "HTML", "``au.AuListedTerroristsProvider``"
   "NZ Designated Terrorist Entities", "New Zealand Police", "HTML", "``nz.NzDesignatedTerroristsProvider``"
   "BR CEIS", "Comptroller General of the Union (CGU)", "CSV", "``br.BrCeisProvider``"
   "UK Disqualified Directors", "Companies House", "HTML", "``ukdq.UkDisqualifiedDirectorsProvider``"
   "CZ Terrorist List", "Government of the Czech Republic (e-Sbírka)", "JSON", "``cz.CzTerroristsProvider``"
   "US SAM Exclusions", "U.S. General Services Administration (SAM.gov)", "CSV", "``ussam.SamExclusionsProvider``"
   "US State FTO", "U.S. Department of State, Bureau of Counterterrorism", "HTML", "``usstate.UsStateFtoProvider``"
   "US State TEL", "U.S. Department of State, Bureau of Counterterrorism", "HTML", "``usstate.UsStateTelProvider``"
   "JP METI End User List", "Ministry of Economy, Trade and Industry (METI)", "PDF", "``jp.JpMetiEndUserListProvider``"
   "BR CNEP", "Comptroller General of the Union (CGU)", "CSV", "``br.BrCnepProvider``"
   "BR TCU Inidoneos", "Federal Court of Accounts (TCU)", "CSV", "``br.BrTcuProvider``"
   "BR TCU Inabilitados", "Federal Court of Accounts (TCU)", "CSV", "``br.BrTcuProvider``"
   "EU ESMA Sanctions", "European Securities and Markets Authority (ESMA)", "JSON", "``eu.EsmaSanctionsProvider``"
   "EU ESMA Suspensions", "European Securities and Markets Authority (ESMA)", "JSON", "``eu.EsmaSuspensionsProvider``"
   "UA GUR War and Sanctions", "Defence Intelligence of Ukraine (GUR)", "HTML", "``ua.UaGurProvider``"
   "IDB Sanctions", "Inter-American Development Bank (IDB) Sanctions Office", "CSV", "``idb.IdbSanctionsProvider``"
   "KE FRC", "Financial Reporting Centre (FRC)", "XLSX", "``ke.KeFrcProvider``"
   "NG NIGSAC", "Nigeria Sanctions Committee (NSC)", "HTML", "``ng.NgNigsacProvider``"
   "ID DTTOT", "Indonesian Financial Transaction Reports and Analysis Centre (PPATK)", "XLSX", "``id.IdDttotProvider``"
   "TN CNLCT", "National Counter-Terrorism Commission (CNLCT)", "XLSX", "``tn.TnCnlctProvider``"
   "TH AMLO", "Anti-Money Laundering Office (AMLO)", "HTML", "``th.ThAmloProvider``"
   "AU Sanctioned Sponsors", "Australian Border Force", "JSON", "``au.AuSanctionedSponsorsProvider``"
   "IN NSE Debarred", "National Stock Exchange of India (NSE)", "XLSX", "``in.InNseDebarredProvider``"
   "CH FINMA Warning List", "Swiss Financial Market Supervisory Authority (FINMA)", "JSON", "``ch.ChFinmaWarningListProvider``"
   "TR SPK Trading Bans", "Capital Markets Board of Turkey (SPK)", "JSON", "``tr.TrSpkTradingBansProvider``"
   "PL Police Wanted", "Polish Police (Komenda Główna Policji)", "HTML", "``pl.PlPoliceWantedProvider``"
   "UK Parliament Members", "UK Parliament", "JSON", "``ukparl.UkParliamentProvider``"
   "CIA World Leaders", "U.S. Central Intelligence Agency", "JSON", "``ciawl.CiaWorldLeadersProvider``"
   "US State Legislators", "Open States (Plural Policy)", "CSV", "``usleg.UsStateLegislatorsProvider``"
   "FR Elected Officials", "French Ministry of the Interior", "CSV", "``fr.FrElectedOfficialsProvider``"
   "BR PEP", "Comptroller General of Brazil (CGU), Portal da Transparência", "CSV", "``br.BrPepProvider``"
   "US Congress Members", "congress-legislators project (unitedstates)", "JSON", "``uscongress.UsCongressProvider``"
   "European Parliament Members", "European Parliament", "JSON", "``euparl.EuParliamentProvider``"
   "US UFLPA Entity List", "US Department of Homeland Security (Forced Labor Enforcement Task Force)", "HTML", "``usdhs.UsUflpaEntityListProvider``"
   "German Bundestag Members", "German Bundestag", "XML", "``debt.DeBundestagProvider``"
   "Canada House of Commons Members", "House of Commons of Canada", "XML", "``cacommons.CaHouseOfCommonsProvider``"
   "Ukraine Verkhovna Rada Members", "Verkhovna Rada of Ukraine", "JSON", "``uarada.UaVerkhovnaRadaProvider``"
   "Poland Sejm Members", "Chancellery of the Sejm of the Republic of Poland", "JSON", "``plsejm.PlSejmProvider``"
   "Norway Storting Members", "Stortinget", "JSON", "``nostorting.NoStortingProvider``"
   "Lithuania Seimas Members", "Office of the Seimas of the Republic of Lithuania", "XML", "``ltseimas.LtSeimasProvider``"
   "Switzerland Federal Assembly and Federal Council Members", "Parliamentary Services of the Swiss Federal Assembly", "JSON", "``chparl.ChParliamentProvider``"
   "Netherlands House of Representatives Members", "Tweede Kamer der Staten-Generaal", "JSON", "``nltk.NlTweedeKamerProvider``"
   "Brazil Chamber of Deputies Members", "Câmara dos Deputados", "JSON", "``brcamara.BrCamaraProvider``"
   "Denmark Folketing Members and Ministers", "Folketinget", "JSON", "``dkft.DkFolketingProvider``"
   "Sweden Riksdag Members", "Sveriges riksdag", "JSON", "``seriksdag.SeRiksdagProvider``"
   "Ireland Oireachtas Members", "Houses of the Oireachtas", "JSON", "``ieoir.IeOireachtasProvider``"
   "Chile Chamber of Deputies Members", "Cámara de Diputadas y Diputados de Chile", "XML", "``clcamara.ClCamaraProvider``"
   "Czech Chamber of Deputies Members", "Poslanecká sněmovna Parlamentu České republiky", "CSV", "``czpsp.CzChamberOfDeputiesProvider``"
   "Brazil Federal Senate Members", "Senado Federal", "JSON", "``brsenado.BrSenadoProvider``"
   "Iceland Althingi Members", "Alþingi", "XML", "``isalthingi.IsAlthingiProvider``"
   "Taiwan Legislative Yuan Members", "Legislative Yuan", "JSON", "``twly.TwLegislativeYuanProvider``"
   "Belgian Chamber of Representatives Members", "Kamer van volksvertegenwoordigers / Chambre des représentants", "HTML", "``bechamber.BeChamberProvider``"
   "Argentina National Senate Members", "Honorable Senado de la Nación Argentina", "JSON", "``arsenado.ArSenadoProvider``"
   "Japan House of Representatives Members", "House of Representatives, Japan (衆議院)", "HTML", "``jpshugiin.JpShugiinProvider``"
   "Japan House of Councillors Members", "House of Councillors, Japan (参議院)", "HTML", "``jpsangiin.JpSangiinProvider``"
   "Croatian Parliament Members", "Hrvatski sabor", "HTML", "``hrsabor.HrSaborProvider``"
   "Bulgaria National Assembly Members", "Народно събрание на Република България", "JSON", "``bgparl.BgNationalAssemblyProvider``"
   "Estonia Riigikogu Members", "Riigikogu", "JSON", "``eeriigikogu.EeRiigikoguProvider``"
   "Luxembourg Chamber of Deputies Members", "Chambre des Députés du Grand-Duché de Luxembourg", "HTML", "``luchd.LuChamberProvider``"
   "Romania Senate Members", "Senatul României", "HTML", "``rosenat.RoSenatProvider``"
   "Northern Ireland Assembly Members", "Northern Ireland Assembly", "JSON", "``niassembly.NiAssemblyProvider``"
   "Serbia National Assembly Members", "National Assembly of the Republic of Serbia", "HTML", "``rsassembly.RsNationalAssemblyProvider``"
   "Kenya National Assembly Members", "Parliament of Kenya", "HTML", "``kenaassembly.KeNationalAssemblyProvider``"
   "Scottish Parliament Members", "Scottish Parliament", "JSON", "``scotparl.ScottishParliamentProvider``"
   "Kenya Senate Members", "Parliament of Kenya", "HTML", "``kesenate.KeSenateProvider``"
   "Bosnia and Herzegovina House of Representatives Members", "Parliamentary Assembly of Bosnia and Herzegovina", "HTML", "``baparl.BaParliamentaryAssemblyProvider``"
   "Italy Senate Members", "Senato della Repubblica", "JSON", "``itsenato.ItSenatoProvider``"
   "Colombia Senate Members", "Senado de la República de Colombia", "HTML", "``cosenado.CoSenadoProvider``"
   "Bolivia Chamber of Deputies Members", "Cámara de Diputados de Bolivia", "HTML", "``bodiputados.BoDiputadosProvider``"
   "US OCC Enforcement Actions", "U.S. Office of the Comptroller of the Currency (OCC)", "JSON", "``usocc.UsOccEnforcementProvider``"
   "US Federal Reserve Enforcement Actions", "Board of Governors of the U.S. Federal Reserve System", "CSV", "``usfed.UsFedEnforcementProvider``"
   "INTERPOL Red Notices", "INTERPOL", "JSON", "``interpol.InterpolRedNoticesProvider``"
   "US Pennsylvania Medicheck List", "Pennsylvania Department of Human Services", "CSV", "``usmedicaid.UsPaMedicheckProvider``"
   "US Arkansas Excluded Provider List", "Arkansas Department of Human Services", "CSV", "``usmedicaid.UsArMedicaidExclusionsProvider``"
   "India Lok Sabha Members", "Lok Sabha Secretariat, Parliament of India", "JSON", "``inloksabha.InLokSabhaProvider``"
   "US New York OMIG Exclusions", "New York State Office of the Medicaid Inspector General (OMIG)", "XLSX", "``usmedicaid.UsNyOmigExclusionsProvider``"
   "US Kentucky Medicaid Terminations", "Kentucky Department for Medicaid Services", "XLSX", "``usmedicaid.UsKyMedicaidTerminationsProvider``"
   "US Maryland Sanctioned Providers", "Maryland Department of Health", "XLSX", "``usmedicaid.UsMdSanctionedProvidersProvider``"
   "ADB Sanctions", "Asian Development Bank (ADB) Office of Anticorruption and Integrity", "JSON", "``adb.AdbSanctionsProvider``"
   "AfDB Debarred", "African Development Bank Group (AfDB) Sanctions Office", "JSON", "``afdb.AfdbDebarredProvider``"
   "BR Central Bank Disqualified Persons", "Central Bank of Brazil (BCB)", "JSON", "``br.BrBcbProvider``"
   "BR Central Bank Prohibited Auditors", "Central Bank of Brazil (BCB)", "JSON", "``br.BrBcbProvider``"
   "UA SFMS Terrorist List", "State Financial Monitoring Service of Ukraine (SFMS)", "XML", "``ua.UaSfmsProvider``"
   "EG Terrorist Entities and Terrorists", "Egyptian Money Laundering and Terrorist Financing Combating Unit (EMLCU)", "XLSX", "``eg.EgTerroristsProvider``"
   "Germany BKA Wanted Persons", "Bundeskriminalamt (BKA)", "HTML", "``debka.BkaWantedProvider``"
   "Netherlands Police Most Wanted", "Politie (Netherlands Police)", "JSON", "``nlpolitie.NlMostWantedProvider``"
   "US State Cuba Restricted and Prohibited Accommodations Lists", "U.S. Department of State", "HTML", "``usstate.UsStateCubaProvider``"
   "US State Anti-Kleptocracy and Human Rights Visa Restrictions", "U.S. Department of State, Bureau of International Narcotics and Law Enforcement Affairs", "HTML", "``usstate.UsStateKleptoProvider``"
   "US SEC Public Alert: Unregistered Soliciting Entities", "U.S. Securities and Exchange Commission", "HTML", "``ussec.SecPauseProvider``"
   "US SEC Distributions to Harmed Investors", "U.S. Securities and Exchange Commission", "HTML", "``ussec.SecHarmedInvestorsProvider``"
   "MY BNM Financial Consumer Alert List", "Bank Negara Malaysia (BNM)", "JSON", "``my.MyBnmAlertProvider``"
   "SI KPK Business Restrictions", "Commission for the Prevention of Corruption of Slovenia (KPK)", "JSON", "``si.SiBusinessRestrictionsProvider``"
   "US Montana Medicaid Exclusions", "Montana Department of Public Health and Human Services (DPHHS)", "XLSX", "``usmedicaid.UsMtMedicaidExclusionsProvider``"
   "US Vermont Medicaid Exclusions", "Department of Vermont Health Access (Vermont Medicaid)", "XLSX", "``usmedicaid.UsVtMedicaidExclusionsProvider``"
   "US Washington Medicaid Terminations", "Washington State Health Care Authority (HCA)", "XLSX", "``usmedicaid.UsWaMedicaidTerminationsProvider``"
   "US Missouri Medicaid Sanctions", "Missouri Medicaid Audit and Compliance (MMAC)", "XLSX", "``usmedicaid.UsMoMedicaidSanctionsProvider``"
   "US Michigan Sanctioned Provider List", "Michigan Department of Health and Human Services (MDHHS)", "XLSX", "``usmedicaid.UsMiMedicaidSanctionsProvider``"
   "US PLUM Policy and Supporting Positions", "US Office of Personnel Management (OPM)", "CSV", "``usplum.UsPlumBookProvider``"
   "Spain Congress of Deputies Members", "Congreso de los Diputados", "JSON", "``escongreso.EsCongresoProvider``"
   "Spain Senate Members", "Senado de España", "XML", "``essenado.EsSenadoProvider``"
   "Romania Chamber of Deputies Members", "Camera Deputaților", "HTML", "``rocdep.RoCdepProvider``"
   "Latvia Saeima Members", "Latvijas Republikas Saeima", "HTML", "``lvsaeima.LvSaeimaProvider``"
   "Hellenic Parliament Members", "Hellenic Parliament", "HTML", "``grparl.GrParliamentProvider``"
   "Finland Eduskunta Members", "Eduskunta", "JSON", "``fieduskunta.FiEduskuntaProvider``"
   "Malta Parliament Members", "Parliament of Malta", "HTML", "``mtparl.MtParliamentProvider``"
   "Cyprus House of Representatives Members", "House of Representatives of Cyprus", "HTML", "``cyparl.CyParliamentProvider``"
   "Slovenia National Assembly Members", "Državni zbor Republike Slovenije", "XML", "``sidz.SiNationalAssemblyProvider``"
   "South Africa Parliament Members", "People's Assembly (Parliamentary Monitoring Group)", "JSON", "``zaparliament.ZaParliamentProvider``"
   "Argentina Chamber of Deputies Members", "Honorable Cámara de Diputados de la Nación", "HTML", "``ardiputados.ArDiputadosProvider``"
   "New Zealand Parliament Members", "Parliamentary Service (New Zealand)", "CSV", "``nzparliament.NzParliamentProvider``"
   "Australia Parliament Members", "Parliament of Australia (Parliamentary Handbook)", "JSON", "``auparliament.AuParliamentProvider``"
   "Philippines Senate Members", "Senate of the Philippines", "JSON", "``phsenate.PhSenateProvider``"
   "EBRD Ineligible Entities", "European Bank for Reconstruction and Development (EBRD)", "JSON", "``ebrd.EbrdIneligibleProvider``"
   "MY SC Investor Alert List", "Securities Commission Malaysia (SC)", "HTML", "``my.MyScInvestorAlertProvider``"
   "MY SC AOB Sanctions", "Securities Commission Malaysia (SC), Audit Oversight Board (AOB)", "HTML", "``my.MyScAobSanctionsProvider``"
   "EE Government Sanctions", "Ministry of Foreign Affairs of Estonia (Välisministeerium)", "HTML", "``ee.EeInternationalSanctionsProvider``"
   "US CBP Withhold Release Orders and Findings", "U.S. Customs and Border Protection (CBP)", "CSV", "``uscbp.UsCbpWroProvider``"
   "Paris MoU Banned Ships", "Paris MoU on Port State Control, via EMSA", "JSON", "``parismou.ParisMouBannedProvider``"
   "Tokyo MoU Detention List", "Tokyo MoU on Port State Control (APCIS)", "HTML", "``tokyomou.TokyoMouDetentionProvider``"
   "Black Sea MoU Detention List", "Black Sea MoU on Port State Control", "HTML", "``bsmou.BlackSeaMouDetentionProvider``"
   "Austria Nationalrat Members", "Parlament Österreich", "JSON", "``atnationalrat.AtNationalratProvider``"
   "Türkiye Grand National Assembly Members", "Türkiye Büyük Millet Meclisi (TBMM)", "HTML", "``trtbmm.TrTbmmProvider``"
   "Colombia Chamber of Representatives Members", "Cámara de Representantes de Colombia", "HTML", "``cocamara.CoCamaraProvider``"
   "Canada Senate Members", "Senate of Canada", "HTML", "``casenate.CaSenateProvider``"
   "Philippines GPPB Blacklist", "Government Procurement Policy Board (GPPB)", "JSON", "``phgppb.PhGppbBlacklistProvider``"
   "US DC Excluded Parties List", "District of Columbia Office of Contracting and Procurement (OCP)", "HTML", "``usdc.UsDcExcludedPartiesProvider``"
   "US FDA Disqualified Clinical Investigators", "U.S. Food and Drug Administration (FDA)", "HTML", "``usfda.UsFdaDisqualifiedInvestigatorsProvider``"
   "US BIS Antiboycott Violations", "U.S. Department of Commerce, Bureau of Industry and Security", "HTML", "``ustrade.BisAntiboycottProvider``"
   "Norway NBIM Excluded Companies", "Norges Bank Investment Management (NBIM)", "HTML", "``nbim.NoNbimExclusionsProvider``"
   "US FinCEN Special Measures", "U.S. Department of the Treasury, Financial Crimes Enforcement Network (FinCEN)", "HTML", "``usfincen.UsFincenSpecialMeasuresProvider``"
   "Paraguay Congress Members", "Congreso Nacional del Paraguay", "JSON", "``pycongreso.PyCongresoProvider``"
   "Honduras National Congress Deputies", "Congreso Nacional de Honduras", "JSON", "``hncongreso.HnCongresoProvider``"
   "Mongolia State Great Khural Members", "State Great Khural of Mongolia (Монгол Улсын Их Хурал)", "JSON", "``mnkhural.MnStateGreatKhuralProvider``"
   "Kyrgyzstan Jogorku Kenesh Deputies", "Jogorku Kenesh of the Kyrgyz Republic", "JSON", "``kgkenesh.KgJogorkuKeneshProvider``"
   "Uzbekistan Senate Members", "Senate of the Oliy Majlis of the Republic of Uzbekistan", "JSON", "``uzsenat.UzSenateProvider``"
   "Albania Kuvendi Members", "Kuvendi i Shqipërisë", "JSON", "``alkuvendi.AlKuvendiProvider``"
   "Montenegro Parliament Members", "Skupština Crne Gore", "JSON", "``meskupstina.MeSkupstinaProvider``"
   "Uzbekistan Legislative Chamber Members", "Oliy Majlis Qonunchilik palatasi", "JSON", "``uzoliymajlis.UzLegislativeChamberProvider``"
   "Bhutan National Council Members", "Parliament of Bhutan (National Council)", "JSON", "``btnc.BtNationalCouncilProvider``"
   "Madagascar National Assembly Members", "Assemblée Nationale de Madagascar", "JSON", "``mgassembly.MgNationalAssemblyProvider``"
   "DR Congo National Assembly Members", "Assemblée Nationale (DR Congo)", "JSON", "``cdassembly.CdNationalAssemblyProvider``"
   "Morocco House of Representatives Members", "data.gov.ma (Chambre des Représentants)", "XLSX", "``machambre.MaHouseOfRepresentativesProvider``"
   "Parliament of Victoria Members", "Parliament of Victoria", "JSON", "``auvicparl.AuVicParliamentProvider``"
   "Peru Congress Members", "Congreso de la República del Perú", "HTML", "``pecongreso.PeCongresoProvider``"
   "Pakistan Senate Members", "Senate of Pakistan", "HTML", "``pksenate.PkSenateProvider``"
   "Nicaragua National Assembly Deputies", "Asamblea Nacional de Nicaragua", "HTML", "``niasamblea.NiAsambleaNacionalProvider``"
   "Benin National Assembly Deputies", "Assemblée Nationale du Bénin", "HTML", "``bjassemblee.BjNationalAssemblyProvider``"
   "Suriname National Assembly Members", "De Nationale Assemblée", "HTML", "``srdna.SrNationalAssemblyProvider``"
   "Kiribati Maneaba ni Maungatabu Members", "Maneaba ni Maungatabu of the Republic of Kiribati", "HTML", "``kimaneaba.KiManeabaProvider``"
   "Tunisia National Council of Regions and Districts Members", "المجلس الوطني للجهات والأقاليم (National Council of Regions and Districts)", "HTML", "``tncnrd.TnCnrdProvider``"
   "Hong Kong Legislative Council Members", "Legislative Council of the Hong Kong Special Administrative Region", "JSON", "``hklegco.HkLegcoProvider``"
   "Australia New South Wales Parliament Members", "Parliament of New South Wales", "JSON", "``aunsw.AuNswParliamentProvider``"
   "Australia South Australian Parliament Members", "Parliament of South Australia", "JSON", "``ausa.AuSaParliamentProvider``"
   "Australia ACT Legislative Assembly Members", "Legislative Assembly for the Australian Capital Territory", "HTML", "``auact.AuActAssemblyProvider``"
   "Australia Northern Territory Legislative Assembly Members", "Legislative Assembly of the Northern Territory", "HTML", "``aunt.AuNtAssemblyProvider``"
   "Australia Tasmanian Parliament Members", "Parliament of Tasmania", "HTML", "``autas.AuTasParliamentProvider``"
   "Australia Western Australian Parliament Members", "Parliament of Western Australia", "HTML", "``auwa.AuWaParliamentProvider``"
   "Singapore Parliament Members", "Parliament of Singapore", "HTML", "``sgparl.SgParliamentProvider``"
   "SG TSFA First Schedule Terrorists", "Attorney-General's Chambers of Singapore (Singapore Statutes Online)", "HTML", "``sg.SgTerroristsProvider``"
   "Malaysia Parliament Members", "Parliament of Malaysia", "HTML", "``myparl.MyParliamentProvider``"
   "Nepal House of Representatives Members", "House of Representatives of Nepal", "JSON", "``npparl.NpParliamentProvider``"
   "Pakistan National Assembly Members", "National Assembly of Pakistan", "HTML", "``pkna.PkNationalAssemblyProvider``"
   "Bangladesh Parliament Members", "Parliament of Bangladesh", "HTML", "``bdparl.BdParliamentProvider``"
   "Tonga Legislative Assembly Members", "Legislative Assembly of Tonga", "HTML", "``tola.ToLegislativeAssemblyProvider``"
   "Marshall Islands Nitijela Members", "Nitijela of the Republic of the Marshall Islands", "HTML", "``mhnitijela.MhNitijelaProvider``"
   "Tunisia Assembly of the Representatives of the People Members", "مجلس نواب الشعب (Assembly of the Representatives of the People)", "HTML", "``tnarp.TnArpProvider``"
   "Bahrain Council of Representatives Members", "Council of Representatives of the Kingdom of Bahrain", "HTML", "``bhnuwab.BhNuwabProvider``"
   "Tanzania National Assembly Members", "Bunge la Tanzania (National Assembly of Tanzania)", "HTML", "``tzbunge.TzBungeProvider``"
   "Zimbabwe Parliament Members", "Parliament of Zimbabwe", "JSON", "``zwparl.ZwParliamentProvider``"
   "Zambia National Assembly Members", "National Assembly of Zambia", "HTML", "``zmassembly.ZmNationalAssemblyProvider``"
   "Palestine National Terrorist Designations", "لجنة تنفيذ قرارات مجلس الامن الدولي (Committee for the Implementation of UN Security Council Resolutions)", "XLSX", "``ps.PsTerroristsProvider``"
   "Saudi Arabia Shura Council Members", "Shura Council of the Kingdom of Saudi Arabia", "HTML", "``sashura.SaShuraProvider``"
   "United Arab Emirates Cabinet Members", "Ministry of Cabinet Affairs, United Arab Emirates", "HTML", "``aecabinet.AeCabinetProvider``"
   "Algeria Council of the Nation Members", "مجلس الأمة (Council of the Nation)", "HTML", "``dzcouncil.DzCouncilNationProvider``"
   "CH FINMA Final Rulings", "Swiss Financial Market Supervisory Authority (FINMA)", "JSON", "``ch.ChFinmaRulingsProvider``"
   "EU Early Detection and Exclusion System", "European Commission (EDES)", "JSON", "``eu.EuEdesProvider``"
   "European Committee of the Regions Members", "European Committee of the Regions", "HTML", "``eucor.EuCorMembersProvider``"
   "Germany Banned Foreign Extremist Organisations", "Bundesamt für Verfassungsschutz (BfV)", "HTML", "``debfv.DeBfvBannedOrganisationsProvider``"
   "Monaco National Council Members", "Conseil National de Monaco", "HTML", "``mccn.McConseilNationalProvider``"
   "Moldova Public Procurement Ban List", "Agenția Achiziții Publice (Public Procurement Agency), Republic of Moldova", "HTML", "``md.MdProcurementBanProvider``"
   "Kazakhstan Kurultai Members", "Kurultai of the Republic of Kazakhstan", "JSON", "``kzkurultai.KzKurultaiProvider``"
   "Bolivia Chamber of Senators Members", "Cámara de Senadores del Estado Plurinacional de Bolivia", "JSON", "``bosenado.BoSenadoProvider``"
   "Panama National Assembly Members", "Asamblea Nacional de Panamá", "JSON", "``paasamblea.PaAsambleaProvider``"
   "Uruguay General Assembly Members", "Parlamento del Uruguay", "HTML", "``uyparlamento.UyParlamentoProvider``"
   "US Tennessee TennCare Terminated Providers", "Tennessee Division of TennCare", "JSON", "``usmedicaid.UsTnTerminatedProvidersProvider``"
   "US ORI PHS Administrative Actions", "U.S. Department of Health and Human Services, Office of Research Integrity", "HTML", "``usori.UsOriAdminActionsProvider``"
   "US FDIC Failed Banks", "Federal Deposit Insurance Corporation", "CSV", "``usfdic.UsFdicFailedBanksProvider``"
   "US State Department Senior Officials", "U.S. Department of State", "HTML", "``usstate.UsStateSeniorOfficialsProvider``"
   "US DEA Fugitives", "U.S. Drug Enforcement Administration", "HTML", "``usdea.UsDeaFugitivesProvider``"
   "US Colorado Medicaid Terminated Providers", "Colorado Department of Health Care Policy and Financing", "XLSX", "``usmedicaid.UsCoMedicaidTerminationsProvider``"
   "US Kansas Medicaid Terminated Providers", "Kansas Department of Health and Environment", "XLSX", "``usmedicaid.UsKsMedicaidTerminationsProvider``"
   "US Massachusetts MassHealth Suspensions and Exclusions", "Massachusetts Executive Office of Health and Human Services (MassHealth)", "XLSX", "``usmedicaid.UsMaMassHealthExclusionsProvider``"
   "US Ohio Medicaid Excluded and Suspended Providers", "Ohio Department of Medicaid", "XLSX", "``usmedicaid.UsOhMedicaidExclusionsProvider``"
   "US SEC Litigation Releases", "U.S. Securities and Exchange Commission", "HTML", "``ussec.SecLitigationReleasesProvider``"
   "Poland Senate Members", "Senate of the Republic of Poland", "HTML", "``plsenat.PlSenateProvider``"
   "Netherlands Senate Members", "Eerste Kamer der Staten-Generaal", "HTML", "``nlek.NlSenateProvider``"
   "German Bundesrat Members", "Bundesrat", "HTML", "``debr.DeBundesratProvider``"
   "Liechtenstein Landtag Members", "Landtag des Fürstentum Liechtensteins", "HTML", "``lilandtag.LiLandtagProvider``"
   "San Marino Great and General Council Members", "Consiglio Grande e Generale", "HTML", "``smconsiglio.SmConsiglioProvider``"
   "Andorra General Council Members", "Consell General d'Andorra", "HTML", "``adconsell.AdConsellGeneralProvider``"
   "Belarus Council of the Republic Members", "Council of the Republic of the National Assembly of the Republic of Belarus", "HTML", "``bysovrep.ByCouncilOfTheRepublicProvider``"
   "Russia Federation Council Members", "Federation Council of the Federal Assembly of the Russian Federation", "HTML", "``rusovfed.RuFederationCouncilProvider``"
   "Azerbaijan Milli Majlis Deputies", "Milli Məclis of Azerbaijan", "HTML", "``azmeclis.AzMilliMajlisProvider``"
   "Turkmenistan Mejlis Deputies", "Mejlis of Turkmenistan", "HTML", "``tmmejlis.TmMejlisProvider``"
   "Tajikistan Majlisi Milli Members", "Majlisi milli of the Majlisi Olii of the Republic of Tajikistan", "HTML", "``tjmajlis.TjMajlisiMilliProvider``"
   "Rwanda Parliament Members", "Parliament of Rwanda", "HTML", "``rwparl.RwParliamentProvider``"
   "Ghana Parliament Members", "Parliament of Ghana", "HTML", "``ghparl.GhParliamentProvider``"
   "Sri Lanka Parliament Members", "Parliament of Sri Lanka", "HTML", "``lkparl.LkParliamentProvider``"
   "Trinidad and Tobago Parliament Members", "Parliament of the Republic of Trinidad and Tobago", "HTML", "``ttparl.TtParliamentProvider``"
   "Côte d'Ivoire Senate Members", "Sénat de Côte d'Ivoire", "HTML", "``cisenat.CiSenateProvider``"
   "Chad Senate Members", "Sénat de la République du Tchad", "HTML", "``tdsenat.TdSenateProvider``"
   "Timor-Leste National Parliament Members", "Parlamento Nacional de Timor-Leste", "HTML", "``tlparlamento.TlParlamentoProvider``"
   "Solomon Islands National Parliament Members", "National Parliament of Solomon Islands", "HTML", "``sbparl.SbParliamentProvider``"
   "Qatar Shura Council Members", "Shura Council of the State of Qatar", "HTML", "``qashura.QaShuraCouncilProvider``"
   "Macao Legislative Assembly Members", "Assembleia Legislativa da Região Administrativa Especial de Macau", "HTML", "``moassembly.MoLegislativeAssemblyProvider``"
   "Vanuatu Parliament Members", "Parliament of the Republic of Vanuatu", "HTML", "``vuparl.VuParliamentProvider``"
   "Cameroon National Assembly Members", "National Assembly of Cameroon", "HTML", "``cmassembly.CmNationalAssemblyProvider``"
   "Guernsey Disqualified Directors", "Guernsey Registry", "HTML", "``ggdq.GgDisqualifiedDirectorsProvider``"
   "ICAC Wanted Persons", "Independent Commission Against Corruption (ICAC), Hong Kong", "HTML", "``hkicac.HkIcacWantedProvider``"
   "NCA Most Wanted", "National Crime Agency (NCA)", "HTML", "``uknca.UkNcaMostWantedProvider``"
   "US Secret Service Most Wanted", "U.S. Secret Service", "HTML", "``usss.UsSecretServiceWantedProvider``"
   "US ICE Most Wanted", "U.S. Immigration and Customs Enforcement (ICE)", "HTML", "``usice.UsIceMostWantedProvider``"
   "US FinCEN Enforcement Actions", "Financial Crimes Enforcement Network (FinCEN)", "HTML", "``usfincenea.UsFincenEnforcementProvider``"
   "Luxembourg CSSF Administrative Sanctions", "Commission de Surveillance du Secteur Financier (CSSF)", "HTML", "``lucssf.LuCssfSanctionsProvider``"
   "US CFTC Enforcement Actions", "U.S. Commodity Futures Trading Commission (CFTC)", "HTML", "``uscftc.UsCftcEnforcementProvider``"
   "Yemen House of Representatives Members", "House of Representatives of Yemen (مجلس النواب)", "JSON", "``yeparl.YeHouseOfRepresentativesProvider``"
   "Hong Kong Principal Officials", "GovHK", "HTML", "``hkpo.HkPrincipalOfficialsProvider``"
   "UK Russia Financial and Investment Restrictions", "Foreign, Commonwealth & Development Office and Office of Financial Sanctions Implementation", "HTML", "``ukinvban.UkInvestmentBansProvider``"
   "Liechtenstein Entsendegesetz Violations", "Amt für Volkswirtschaft (Office of Economic Affairs), Liechtenstein", "PDF", "``lientsg.LiPostingViolationsProvider``"
   "Flemish Parliament Members", "Vlaams Parlement", "XML", "``beflemish.BeFlemishParliamentProvider``"
   "Somalia Senate Members", "Aqalka Sare ee Baarlamaanka Federaalka Soomaaliya (Upper House of the Federal Parliament of Somalia)", "HTML", "``sosenate.SoSenateProvider``"
   "Burkina Faso Legislative Assembly Members", "Assemblée législative du peuple du Burkina Faso", "HTML", "``bfalp.BfLegislativeAssemblyProvider``"
   "Azerbaijan Domestic Sanctions List", "State Security Service of the Republic of Azerbaijan (Targeted Financial Sanctions)", "XML", "``aztfs.AzDomesticListProvider``"
   "Czech National Sanctions List", "Ministry of Foreign Affairs of the Czech Republic", "CSV", "``czsanctions.CzNationalSanctionsProvider``"
   "Hong Kong Targeted Financial Sanctions", "Commerce and Economic Development Bureau (CEDB), Hong Kong", "XML", "``hktfs.HkCedbSanctionsProvider``"
   "US BIS Antiboycott Requester List", "U.S. Department of Commerce, Bureau of Industry and Security", "CSV", "``usbisoac.BisRequesterListProvider``"
   "Denmark PEP List", "Finanstilsynet (Danish Financial Supervisory Authority)", "XLSX", "``dkpep.DkPepListProvider``"
   "Lithuania State-Owned Enterprise Managers", "Valdymo koordinavimo centras (Governance Coordination Centre)", "XLSX", "``ltsoe.LtSoeManagersProvider``"
   "Luxembourg Mayors and Aldermen", "Ministère des Affaires intérieures (Luxembourg)", "CSV", "``lucolleges.LuMayorsAldermenProvider``"
   "Gabon Senate Members", "Sénat de la République Gabonaise", "JSON", "``gasenat.GaSenateProvider``"
   "Gabon National Assembly Deputies", "Assemblée Nationale du Gabon", "JSON", "``gaassembly.GaNationalAssemblyProvider``"
   "Cameroon Senate Members", "Sénat du Cameroun", "HTML", "``cmsenat.CmSenateProvider``"
   "Cayman Islands Grand Court Judges", "Cayman Islands Law Courts (Judicial Administration)", "HTML", "``kyjudges.KyGrandCourtJudgesProvider``"
   "Kenya High Court Judges", "The Judiciary of Kenya", "HTML", "``kejudges.KeHighCourtJudgesProvider``"
   "US South Carolina Medicaid Exclusions", "South Carolina Department of Health and Human Services (SCDHHS)", "XLSX", "``usmedicaid.UsScMedicaidExclusionsProvider``"
   "US North Dakota Medicaid Exclusions", "North Dakota Health and Human Services", "XLSX", "``usmedicaid.UsNdMedicaidExclusionsProvider``"
   "US Indiana Medicaid Terminations", "Indiana Family and Social Services Administration, Office of Medicaid Policy and Planning (OMPP)", "XLSX", "``usmedicaid.UsInMedicaidTerminationsProvider``"
   "US Wyoming Medicaid Exclusions", "Wyoming Department of Health", "PDF", "``usmedicaid.UsWyMedicaidExclusionsProvider``"
   "Russia State Duma Deputies", "State Duma of the Federal Assembly of the Russian Federation", "JSON", "``ruduma.RuStateDumaProvider``"
   "Indonesia Regional Representative Council Members", "Dewan Perwakilan Daerah Republik Indonesia", "JSON", "``iddpd.IdDpdProvider``"
   "Senegal National Assembly Deputies", "Vie publique Sénégal", "JSON", "``snassembly.SnNationalAssemblyProvider``"
   "Micronesia Congress Members", "Congress of the Federated States of Micronesia", "JSON", "``fmcongress.FmCongressProvider``"
   "Côte d'Ivoire National Assembly Deputies", "Assemblée nationale de Côte d'Ivoire", "PDF", "``ciassembly.CiNationalAssemblyProvider``"
   "Kenya Court of Appeal Judges", "The Judiciary of Kenya", "HTML", "``kejudges.KeCourtOfAppealJudgesProvider``"
   "Kenya Environment and Land Court Judges", "The Judiciary of Kenya", "HTML", "``kejudges.KeEnvironmentLandCourtJudgesProvider``"
   "Kenya Employment and Labour Relations Court Judges", "The Judiciary of Kenya", "HTML", "``kejudges.KeEmploymentLabourCourtJudgesProvider``"
   "Cayman Islands Court of Appeal Judges", "Cayman Islands Law Courts (Judicial Administration)", "HTML", "``kyjudges.KyCourtOfAppealJudgesProvider``"
   "Cayman Islands Magistrates", "Cayman Islands Law Courts (Judicial Administration)", "HTML", "``kyjudges.KyMagistratesProvider``"
   "Canada Foreign Heads of Mission", "Global Affairs Canada (Office of Protocol of Canada)", "HTML", "``caprotocol.CaHeadsOfMissionProvider``"
   "China National People's Congress Deputies", "National People's Congress of the People's Republic of China (中国人大网)", "HTML", "``cnnpc.CnNpcDeputiesProvider``"
   "Lithuania Illegal Gambling Operators", "Lošimų priežiūros tarnyba (Gambling Supervisory Authority under the Ministry of Finance)", "HTML", "``ltlpt.LtIllegalGamblingProvider``"
   "US Nebraska Medicaid Excluded Providers", "Nebraska Department of Health and Human Services", "PDF", "``usmedicaid.UsNeMedicaidExclusionsProvider``"
   "US Delaware Sanctioned Providers", "Delaware Department of Health and Social Services (Delaware Medical Assistance Program)", "PDF", "``usmedicaid.UsDeSanctionedProvidersProvider``"

Entity Model
------------

.. graphviz::

   digraph entity_model {
       rankdir=TB;
       node [shape=record, fontname="Helvetica", fontsize=10];

       entity [label="{SanctionedEntity|id : String\lentityType : EntityType\llistSource : ListSource\lprimaryName : NameInfo\lgender : Gender\ldeceased : Boolean\lremarks : String\llistingReasons : List<String>\lvessel : VesselDetails\llastUpdated : Instant\l}"];
       alias  [label="{NameInfo|fullName : String\lfirstName : String\llastName : String\lnameType : NameType\lnameStrength : NameStrength\lscriptType : ScriptType\l}"];
       addr   [label="{Address|street : String\lcity : String\lstateOrProvince : String\lpostalCode : String\lcountry : String\lfullAddress : String\l}"];
       ident  [label="{Identifier|type : IdentifierType\lvalue : String\lcountry : String\l}"];
       prog   [label="{SanctionsProgram|code : String\l}"];

       entity -> alias  [label="aliases *", fontsize=9];
       entity -> addr   [label="addresses *", fontsize=9];
       entity -> ident  [label="identifiers *", fontsize=9];
       entity -> prog   [label="programs *", fontsize=9];
       entity -> alias  [label="primaryName 1", fontsize=9, style=dashed];
   }

Delta Detection
---------------

The ``IngestionOrchestrator`` tracks list metadata (ETag, last-fetched timestamp) per
source. On refresh, it compares incoming entities against the current index by entity
hash — only additions and modifications trigger index updates. The ``IngestionReport``
records per-source status, entity count, duration, and any errors.

Custom List Loader
------------------

Extend ``AbstractListProvider`` and implement ``parseResponse``. The base class downloads the
file, retries failed requests, checks for updates and keeps the list metadata. Each list needs
its own value in ``ListSource`` (``MY_LIST`` here) and its entries in ``SourceCatalog``, so add
those first. This example reads a file with one name per line:

.. code-block:: java

   package dev.sieve.ingest.mylist;

   import dev.sieve.core.model.EntityType;
   import dev.sieve.core.model.ListSource;
   import dev.sieve.core.model.NameInfo;
   import dev.sieve.core.model.NameType;
   import dev.sieve.core.model.SanctionedEntity;
   import dev.sieve.core.model.SanctionsProgram;
   import dev.sieve.ingest.AbstractListProvider;
   import java.net.URI;
   import java.nio.charset.StandardCharsets;
   import java.time.Instant;
   import java.util.List;

   public final class MyListProvider extends AbstractListProvider {

       public MyListProvider() {
           super(ListSource.MY_LIST, URI.create("https://example.org/names.txt"), "text/plain");
       }

       @Override
       protected List<SanctionedEntity> parseResponse(byte[] responseBody) {
           return new String(responseBody, StandardCharsets.UTF_8)
                   .lines()
                   .map(String::strip)
                   .filter(name -> !name.isEmpty())
                   .map(MyListProvider::toEntity)
                   .toList();
       }

       private static SanctionedEntity toEntity(String name) {
           NameInfo primaryName =
                   new NameInfo(name, null, null, null, null, NameType.PRIMARY, null, null);
           return new SanctionedEntity(
                   "my-list-" + name, // an id prefix that no other list uses
                   EntityType.INDIVIDUAL,
                   ListSource.MY_LIST,
                   primaryName,
                   List.of(), // aliases
                   List.of(), // addresses
                   List.of(), // identifiers
                   List.of(), // nationalities
                   List.of(), // citizenships
                   List.of(), // dates of birth
                   List.of(), // places of birth
                   null, // remarks
                   List.of(new SanctionsProgram("MY LIST", null, ListSource.MY_LIST)),
                   null, // listed date
                   Instant.now());
       }
   }

To add a list to Sieve itself, follow "Adding a data source" in ``CONTRIBUTING.md``. It names
every file the change touches.

Register the provider with the orchestrator:

.. code-block:: java

   var orchestrator = new IngestionOrchestrator(List.of(
       new OfacSdnProvider(),
       new MyListProvider()
   ));
   orchestrator.ingest(entityIndex);

.. tip::

   Use ``HttpClientFactory`` from ``sieve-ingest`` for TLS-configured HTTP clients
   with connection pooling and timeout defaults tuned for government endpoints.
